import tkinter as tk
from tkinter import messagebox
import cv2
import face_recognition
import numpy as np
import json
import requests
from PIL import Image, ImageTk

API_URL = "http://localhost:8080/api/empleados"

class FaceApp:
    def __init__(self, root):
        self.root = root
        self.root.title("Registro de Empleado con Rostro")
        self.root.geometry("700x800")
        self.root.resizable(False, False)

        frame = tk.Frame(root)
        frame.pack(pady=10)

        # Campos
        labels = [
            "Nombre del usuario:", "DPI:", "Fecha de nacimiento (YYYY-MM-DD):",
            "Sexo:", "Teléfono:", "Correo:", "Área (Ej: Gerente):", "Puesto:"
        ]

        self.entries = []
        for i, text in enumerate(labels):
            label = tk.Label(frame, text=text)
            label.grid(row=i, column=0, sticky="w", padx=10, pady=5)
            entry = tk.Entry(frame, width=35)
            entry.grid(row=i, column=1, padx=5, pady=5)
            self.entries.append(entry)

        # Botón a la derecha (columna 2)
        self.register_button = tk.Button(frame, text="Registrar Empleado", command=self.registrar_rostro, bg="green", fg="white")
        self.register_button.grid(row=3, column=2, rowspan=3, padx=20, pady=5)

        # Cámara
        self.video_label = tk.Label(root)
        self.video_label.pack(pady=10)

        self.captura = cv2.VideoCapture(0)
        self.actualizar_video()

    def actualizar_video(self):
        ret, frame = self.captura.read()
        if ret:
            rgb = cv2.cvtColor(frame, cv2.COLOR_BGR2RGB)
            img = Image.fromarray(rgb)
            imgtk = ImageTk.PhotoImage(image=img)
            self.video_label.imgtk = imgtk
            self.video_label.configure(image=imgtk)
        self.root.after(10, self.actualizar_video)

    def registrar_rostro(self):
        valores = [e.get().strip() for e in self.entries]
        campos = ["nombre", "dpi", "fechaNacimiento", "sexo", "telefono", "correo", "area", "puesto"]
        datos = dict(zip(campos, valores))

        if not datos["nombre"] or not datos["dpi"] or not datos["area"] or not datos["puesto"]:
            messagebox.showwarning("Error", "Debes completar los campos obligatorios.")
            return

        ret, frame = self.captura.read()
        if not ret:
            messagebox.showerror("Error", "No se pudo acceder a la cámara.")
            return

        rgb = cv2.cvtColor(frame, cv2.COLOR_BGR2RGB)
        boxes = face_recognition.face_locations(rgb)

        if not boxes:
            messagebox.showwarning("Error", "No se detectó ningún rostro.")
            return

        try:
            encoding = face_recognition.face_encodings(rgb, known_face_locations=boxes, model="large")[0]
            datos["encoding"] = json.dumps(encoding.tolist())   # 👈 Esto corrige el error 500
            datos["estado"] = 1

            response = requests.post(API_URL, json=datos)
            if response.status_code == 200:
                messagebox.showinfo("Éxito", f"Empleado {datos['nombre']} registrado correctamente.")
            else:
                messagebox.showerror("Error", f"Fallo al enviar. Código: {response.status_code}")
        except Exception as e:
            messagebox.showerror("Error", f"Error en el proceso: {e}")

    def cerrar(self):
        self.captura.release()
        self.root.destroy()

if __name__ == "__main__":
    root = tk.Tk()
    app = FaceApp(root)
    root.protocol("WM_DELETE_WINDOW", app.cerrar)
    root.mainloop()
