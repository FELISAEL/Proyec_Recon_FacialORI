from flask import Flask, request, jsonify
import threading
import tkinter as tk
from flask_cors import CORS
from tkinter import messagebox
import cv2
import face_recognition
import numpy as np
import requests
import os
from PIL import Image, ImageTk
import dlib
from scipy.spatial import distance
import time
import winsound
from io import BytesIO
import base64
import unicodedata  # Ya debes tenerlo
from controlador_arduino import ControladorArduino

def normalizar(texto):
    if not texto:
        return ""
    return ''.join(
        c for c in unicodedata.normalize('NFD', texto)
        if unicodedata.category(c) != 'Mn'
    ).lower().strip()


# Configuración de rutas backend
API_URL = "http://localhost:8080/api/empleados/verificar"
POST_LOG_URL = "http://localhost:8080/api/accesos"
POST_FALLIDO_URL = "http://localhost:8080/api/intentos"

app = Flask(__name__)
CORS(app)

class VerificadorFacial:
    def __init__(self, root, area_permitida):
        self.root = root
        self.root.title("Verificación de Accesos")
        self.root.resizable(False, False)
        self.status = tk.StringVar(value="Esperando reconocimiento...")
        self.arduino = ControladorArduino('COM3')  # Puerto usado en el IDE


        self.tipo_var = tk.StringVar(value="Entrada")
        frame_tipo = tk.Frame(root)
        frame_tipo.pack(pady=5)
        tk.Label(frame_tipo, text="Tipo de acceso:").pack(side="left")
        tk.Radiobutton(frame_tipo, text="Entrada", variable=self.tipo_var, value="Entrada").pack(side="left")
        tk.Radiobutton(frame_tipo, text="Salida", variable=self.tipo_var, value="Salida").pack(side="left")

        self.video_label = tk.Label(root)
        self.video_label.pack()
        self.label_estado = tk.Label(root, textvariable=self.status, font=("Arial", 14), fg="blue")
        self.label_estado.pack(pady=10)

        btn_cerrar = tk.Button(root, text="Cerrar Cámara", bg="red", fg="white", command=self.cerrar)
        btn_cerrar.pack(pady=5)

        self.area_permitida = area_permitida
        self.camara = cv2.VideoCapture(0)

        if not self.camara.isOpened():
            messagebox.showerror("Error", "No se pudo abrir la cámara (ID 0)")
            self.root.after(100, self.root.quit)
            return

        self.camara.set(cv2.CAP_PROP_FRAME_WIDTH, 640)
        self.camara.set(cv2.CAP_PROP_FRAME_HEIGHT, 480)
        self.camara.set(cv2.CAP_PROP_FPS, 15)

        self.detector = dlib.get_frontal_face_detector()
        predictor_path = "shape_predictor_68_face_landmarks.dat"
        if not os.path.isfile(predictor_path):
            messagebox.showerror("Error", f"No se encontró {predictor_path}")
            self.root.after(100, self.root.quit)
            return

        self.predictor = dlib.shape_predictor(predictor_path)
        self.EAR_UMBRAL = 0.25
        self.CONT_FRAMES_PARPADEO = 0
        self.PARPADEO_DETECTADO = False
        self.ULTIMA_VERIFICACION = time.time()
        self.verificado = False

        self.actualizar_video()

    def calcular_ear(self, eye):
        A = distance.euclidean(eye[1], eye[5])
        B = distance.euclidean(eye[2], eye[4])
        C = distance.euclidean(eye[0], eye[3])
        return (A + B) / (2.0 * C)

    def verificar_parpadeo(self, frame):
        gris = cv2.cvtColor(frame, cv2.COLOR_BGR2GRAY)
        rostros = self.detector(gris)
        for rostro in rostros:
            landmarks = self.predictor(gris, rostro)
            ojos_izq = [(landmarks.part(i).x, landmarks.part(i).y) for i in range(36, 42)]
            ojos_der = [(landmarks.part(i).x, landmarks.part(i).y) for i in range(42, 48)]
            ear = (self.calcular_ear(ojos_izq) + self.calcular_ear(ojos_der)) / 2.0
            if ear < self.EAR_UMBRAL:
                self.CONT_FRAMES_PARPADEO += 1
            else:
                if self.CONT_FRAMES_PARPADEO >= 2:
                    self.PARPADEO_DETECTADO = True
                    self.verificado = False
                    print(" Parpadeo detectado")
                self.CONT_FRAMES_PARPADEO = 0

    def frame_a_base64(self, frame):
        rgb = cv2.cvtColor(frame, cv2.COLOR_BGR2RGB)
        im = Image.fromarray(rgb)
        buffer = BytesIO()
        im.save(buffer, format="JPEG")
        return base64.b64encode(buffer.getvalue()).decode("utf-8")

    def verificar_rostro_en_api(self, encoding_actual):


        if self.verificado or time.time() - self.ULTIMA_VERIFICACION < 2:
            return
        self.ULTIMA_VERIFICACION = time.time()
        self.verificado = True

        try:
            tipo = self.tipo_var.get()
            payload = {"encoding": str(encoding_actual)}
            response = requests.post(API_URL, json=payload)

            if response.status_code == 200:
                resultado = response.json()
                empleado_id = resultado.get("id")
                nombre = resultado.get("nombre")
                area_empleado = resultado.get("area")

                if normalizar(area_empleado) != normalizar(self.area_permitida):


                    self.status.set(f"Acceso denegado: no pertenece al área {self.area_permitida}")
                    winsound.Beep(1000, 300)
                    print(f" Acceso denegado a {nombre} del área {area_empleado}")

                    imagen_base64 = self.frame_a_base64(self.frame_actual)
                    fallido = {
                        
    "idEmpleado": empleado_id,
    "fecha": time.strftime("%Y-%m-%d %H:%M:%S"),
    "area": self.area_permitida,  # ✅ este campo es el importante
    "motivo": "Área incorrecta",
    "imagenBase64": imagen_base64
}

                  
                    requests.post(POST_FALLIDO_URL, json=fallido)
                    return 

                self.status.set(f"{nombre} ({area_empleado}) - Acceso concedido ({tipo})")
                print(f"Acceso concedido: {nombre} ({tipo})")
                self.arduino.enviar_comando(b'1')
                time.sleep(2)
                self.arduino.enviar_comando(b'0')
                post_data = {
                    "empleadoId": empleado_id,
                    "resultado": "Autorizado",
                    "motivo": "Reconocimiento exitoso",
                    "tipo": tipo,
                    "opcion": 1,
                     "area": area_empleado 
                }
                r2 = requests.post(POST_LOG_URL, json=post_data)
                if r2.status_code != 200:
                    self.status.set("Acceso rechazado por lógica de backend.")
                    print(" Rechazado por backend")

            elif response.status_code == 404:
                self.status.set("Usuario no encontrado")
                winsound.Beep(1000, 300)
                print("⚠ Usuario no identificado")

                imagen_base64 = self.frame_a_base64(self.frame_actual)
                intento_fallido = {
                   "idEmpleado": None,
    "fecha": time.strftime("%Y-%m-%d %H:%M:%S"),
    "area": self.area_permitida,  # ✅ este campo es clave para registrar dónde fue
    "motivo": "Usuario no registrado",
    "imagenBase64": imagen_base64 
                }
                requests.post(POST_FALLIDO_URL, json=intento_fallido)

            else:
                self.status.set(f"Error API: {response.status_code}")
                print(f" Error en API: {response.status_code}")

        except Exception as e:
            self.status.set(f"Error conexión API: {e}")
            print(f"Error conexión API: {e}")

    def actualizar_video(self):
        ret, frame = self.camara.read()
        if ret:
            self.frame_actual = frame.copy()
            self.verificar_parpadeo(frame)
            if not self.PARPADEO_DETECTADO:
                self.status.set("Parpadea para continuar")
                self.mostrar_frame(frame)
                self.root.after(100, self.actualizar_video)
                return

            rgb = cv2.cvtColor(frame, cv2.COLOR_BGR2RGB)
            boxes = face_recognition.face_locations(rgb)
            encs = face_recognition.face_encodings(rgb, boxes)

            for enc in encs:
                self.verificar_rostro_en_api(enc.tolist())

            self.mostrar_frame(rgb)

        self.root.after(100, self.actualizar_video)

    def mostrar_frame(self, frame):
        img = Image.fromarray(cv2.cvtColor(frame, cv2.COLOR_BGR2RGB))
        imgtk = ImageTk.PhotoImage(image=img)
        self.video_label.imgtk = imgtk
        self.video_label.configure(image=imgtk)

    def cerrar(self):
        if self.camara:
            self.camara.release()
        if hasattr(self, 'arduino'):
            self.arduino.cerrar()
        self.root.destroy()

@app.route("/iniciar-reconocimiento", methods=["POST"])
def iniciar_reconocimiento():
    data = request.get_json()
    area = data.get("area", "Administración")

    def lanzar():
        root = tk.Tk()
        app = VerificadorFacial(root, area_permitida=area)
        root.protocol("WM_DELETE_WINDOW", app.cerrar)
        root.mainloop()

    threading.Thread(target=lanzar).start()
    return jsonify({"mensaje": f"Cámara iniciada para área {area}."})

if __name__ == "__main__":
    app.run(port=5000)



    #esto sirve para ejecutar reconocimineto:   python reconocimiento.py
