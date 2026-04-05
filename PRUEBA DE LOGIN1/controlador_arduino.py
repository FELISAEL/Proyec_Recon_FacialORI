import serial  # Importa la biblioteca 'serial' para comunicación con el puerto serial (Arduino)
import time    # Importa la biblioteca 'time' para manejar pausas

# Clase para controlar un Arduino por puerto serial
class ControladorArduino:
    # Método constructor: se ejecuta al crear una instancia de la clase
    def __init__(self, puerto='COM3', baudrate=9600):
        try:
            # Intenta abrir la conexión serial con el Arduino
            self.arduino = serial.Serial(puerto, baudrate)
            time.sleep(2)  # Espera 2 segundos para que el Arduino se inicialice correctamente
            print(f"Arduino conectado en {puerto}")
        except Exception as e:
            # Si hay un error, no se conecta y lo informa
            self.arduino = None
            print(f"⚠ No se pudo conectar con Arduino: {e}")

    # Método para enviar un comando al Arduino con opción de espera
    def enviar_comando(self, comando: bytes, esperar=False):
        # Verifica si el Arduino está conectado y el puerto está abierto
        if self.arduino and self.arduino.is_open:
            try:
                # Envía el comando en bytes al Arduino
                self.arduino.write(comando)
                # Si se solicita, espera 6.5 segundos (lo que dura la acción en Arduino)
                if esperar:
                    time.sleep(6.5)
            except Exception as e:
                # Si ocurre un error al enviar el comando, lo informa
                print(f"⚠ Error al enviar comando: {e}")

    # Método para cerrar la conexión con el Arduino
    def cerrar(self):
        # Verifica si el Arduino está conectado y el puerto está abierto
        if self.arduino and self.arduino.is_open:
            # Cierra el puerto serial
            self.arduino.close()
            print("🔌 Arduino desconectado")
