import tkinter as tk
from tkinter import messagebox
import requests

API_URL = "http://localhost:8080/api/administradores/Login"  # Tu backend debe estar escuchando aquí

class AdminApp:
    def __init__(self, root):
        self.root = root
        self.root.title("Login Administrador")
        self.root.resizable(False, False)

        # Usuario
        self.label_user = tk.Label(root, text="Usuario:")
        self.label_user.pack(pady=5)
        self.entry_user = tk.Entry(root, width=30)
        self.entry_user.pack(pady=5)

        # Contraseña
        self.label_pass = tk.Label(root, text="Contraseña:")
        self.label_pass.pack(pady=5)
        self.entry_pass = tk.Entry(root, show="*", width=30)
        self.entry_pass.pack(pady=5)

        # Botón acceder
        self.login_button = tk.Button(root, text="Acceder", command=self.login_admin)
        self.login_button.pack(pady=10)

    def login_admin(self):
        username = self.entry_user.get().strip()
        password = self.entry_pass.get().strip()

        if not username or not password:
            messagebox.showwarning("Error", "Debes ingresar usuario y contraseña.")
            return

        try:
            response = requests.post(API_URL, json={
                "usuario": username,
                "contrasena": password
            })

            if response.status_code == 200:
                messagebox.showinfo("✅ Acceso concedido", "Bienvenido al panel de administración.")
            elif response.status_code == 401:
                messagebox.showerror("❌ Acceso denegado", "Usuario o contraseña incorrectos.")
            else:
                messagebox.showerror("❌ Error", f"Respuesta inesperada: {response.status_code}")
        except Exception as e:
            messagebox.showerror("❌ Error de conexión", f"No se pudo conectar al backend:\n{e}")

    def cerrar(self):
        self.root.destroy()

if __name__ == "__main__":
    root = tk.Tk()
    app = AdminApp(root)
    root.protocol("WM_DELETE_WINDOW", app.cerrar)
    root.mainloop()
