

import tkinter as tk
from tkinter import messagebox
import cv2
import face_recognition
import numpy as np
import requests
import json
from PIL import Image, ImageTk
import time
import dlib
from scipy.spatial import distance

GET_URL = "http://localhost:8080/api/rostros"
POST_URL = "http://localhost:8080/api/accesos"

class VerificadorFacial:
    def __init__(self, root):
        self.root = root
        self.root.title("Verificación de Accesos")
        self.root.resizable(False, False)

        self.status = tk.StringVar()
        self.status.set("Esperando reconocimiento...")

        self.video_label = tk.Label(root)
        self.video_label.pack()

        self.label_estado = tk.Label(root, textvariable=self.status, font=("Arial", 14), fg="blue")
        self.label_estado.pack(pady=10)

        self.encodings, self.nombres = self.cargar_encodings()

        self.ultimos_autorizados = {}
        self.camara = cv2.VideoCapture(0)

        # Inicialización de parpadeo dlib
        self.detector = dlib.get_frontal_face_detector()
        self.predictor = dlib.shape_predictor("shape_predictor_68_face_landmarks (1).dat")

        self.EAR_UMBRAL = 0.25
        self.CONT_FRAMES_PARPADEO = 0
        self.PARPADEO_DETECTADO = False

        self.actualizar_video()

    def cargar_encodings(self):
        try:
            response = requests.get(GET_URL)
            data = response.json()
            encodings = []
            nombres = []
            for item in data:
                enc = json.loads(item["encoding"])
                encodings.append(enc)
                nombres.append(item["nombre"])
            return encodings, nombres
        except Exception as e:
            messagebox.showerror("Error", f"No se pudo cargar la base de datos: {e}")
            self.root.destroy()
            return [], []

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

            ear_izq = self.calcular_ear(ojos_izq)
            ear_der = self.calcular_ear(ojos_der)
            ear_prom = (ear_izq + ear_der) / 2.0

            if ear_prom < self.EAR_UMBRAL:
                self.CONT_FRAMES_PARPADEO += 1
            else:
                if self.CONT_FRAMES_PARPADEO >= 2:
                    self.PARPADEO_DETECTADO = True
                    print("✔ Parpadeo detectado (persona real)")
                self.CONT_FRAMES_PARPADEO = 0

    def actualizar_video(self):
        ret, frame = self.camara.read()
        if ret:
            # Primero verificar parpadeo
            self.verificar_parpadeo(frame)

            if not self.PARPADEO_DETECTADO:
                self.status.set("🛑 Muestra que eres real (parpadea)")
                img = Image.fromarray(cv2.cvtColor(frame, cv2.COLOR_BGR2RGB))
                imgtk = ImageTk.PhotoImage(image=img)
                self.video_label.imgtk = imgtk
                self.video_label.configure(image=imgtk)
                self.root.after(10, self.actualizar_video)
                return  # Si no parpadeó, no reconoce

            # Si parpadeó, permite reconocimiento
            rgb = cv2.cvtColor(frame, cv2.COLOR_BGR2RGB)
            small = cv2.resize(rgb, (0, 0), fx=0.75, fy=0.75)
            boxes = face_recognition.face_locations(small)
            encs = face_recognition.face_encodings(small, boxes)

            for (top, right, bottom, left), enc in zip(boxes, encs):
                matches = face_recognition.compare_faces(self.encodings, enc)
                name = "Desconocido"

                distances = face_recognition.face_distance(self.encodings, enc)
                best = np.argmin(distances)
                if matches[best]:
                    name = self.nombres[best]

                cv2.rectangle(rgb, (left*4//3, top*4//3), (right*4//3, bottom*4//3), (0, 255, 0), 2)
                cv2.putText(rgb, name, (left*4//3, top*4//3 - 10), cv2.FONT_HERSHEY_SIMPLEX, 0.9, (0, 255, 0), 2)

                self.status.set(f"Detectado: {name}")

                if name != "Desconocido":
                    ahora = time.time()
                    if name not in self.ultimos_autorizados or (ahora - self.ultimos_autorizados[name] > 10):
                        try:
                            post_data = {"nombre": name, "estado": "autorizado"}
                            requests.post(POST_URL, json=post_data)
                            self.status.set(f"✔ Acceso concedido a {name} (puerta abierta)")
                            self.ultimos_autorizados[name] = ahora
                        except Exception as e:
                            self.status.set(f"❌ Error al enviar: {e}")

            img = Image.fromarray(rgb)
            imgtk = ImageTk.PhotoImage(image=img)
            self.video_label.imgtk = imgtk
            self.video_label.configure(image=imgtk)

        self.root.after(10, self.actualizar_video)

    def cerrar(self):
        self.camara.release()
        self.root.destroy()

if __name__ == "__main__":
    root = tk.Tk()
    app = VerificadorFacial(root)
    root.protocol("WM_DELETE_WINDOW", app.cerrar)
    root.mainloop()
