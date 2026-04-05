from controlador_arduino import ControladorArduino
import time

arduino = ControladorArduino('COM3')  # Asegurate que sea el mismo puerto de tu IDE

print("🔆 Encendiendo LED por 2 segundos...")
arduino.enviar_comando(b'1')  # Encender LED
time.sleep(2)
arduino.enviar_comando(b'0')  # Apagar LED
print("✅ LED apagado.")

arduino.cerrar()
