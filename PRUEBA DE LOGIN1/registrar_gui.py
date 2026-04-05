from flask import Flask, jsonify
from flask_cors import CORS
import cv2
import face_recognition
import numpy as np
import dlib
from scipy.spatial import distance
import threading

app = Flask(__name__)
CORS(app)  #  Permitir peticiones desde HTML en otro puerto (Live Server)

# Ruta del modelo de landmarks
predictor_path = "shape_predictor_68_face_landmarks.dat"

# Inicializar Dlib
detector = dlib.get_frontal_face_detector()
predictor = dlib.shape_predictor(predictor_path)

# Parpadeo
EAR_UMBRAL = 0.25
CONT_FRAMES_PARPADEO = 0
PARPADEO_DETECTADO = False
captura_exitosa = False
encoding_resultado = None

def calcular_ear(eye):
    A = distance.euclidean(eye[1], eye[5])
    B = distance.euclidean(eye[2], eye[4])
    C = distance.euclidean(eye[0], eye[3])
    return (A + B) / (2.0 * C)

def abrir_camara():
    global PARPADEO_DETECTADO, CONT_FRAMES_PARPADEO, captura_exitosa, encoding_resultado

    cap = cv2.VideoCapture(0)
    if not cap.isOpened():
        print(" No se pudo abrir la cámara.")
        return

    print(" Cámara abierta... esperando rostro y parpadeo.")

    while True:
        ret, frame = cap.read()
        if not ret:
            continue

        gris = cv2.cvtColor(frame, cv2.COLOR_BGR2GRAY)
        rostros = detector(gris)

        for rostro in rostros:
            landmarks = predictor(gris, rostro)
            ojos_izq = [(landmarks.part(i).x, landmarks.part(i).y) for i in range(36, 42)]
            ojos_der = [(landmarks.part(i).x, landmarks.part(i).y) for i in range(42, 48)]
            ear = (calcular_ear(ojos_izq) + calcular_ear(ojos_der)) / 2.0

            if ear < EAR_UMBRAL:
                CONT_FRAMES_PARPADEO += 1
            else:
                if CONT_FRAMES_PARPADEO >= 2:
                    PARPADEO_DETECTADO = True
                    print("Parpadeo detectado.")
                CONT_FRAMES_PARPADEO = 0

        if PARPADEO_DETECTADO:
            rgb = cv2.cvtColor(frame, cv2.COLOR_BGR2RGB)
            boxes = face_recognition.face_locations(rgb)
            encs = face_recognition.face_encodings(rgb, boxes)
            if encs:
                encoding_resultado = encs[0]
                captura_exitosa = True
                break

        cv2.imshow("Captura facial (presiona Q para cerrar)", frame)
        if cv2.waitKey(1) & 0xFF == ord('q'):
            break

    cap.release()
    cv2.destroyAllWindows()

@app.route('/capturar-rostro', methods=['GET'])
def capturar_rostro():
    global PARPADEO_DETECTADO, CONT_FRAMES_PARPADEO, captura_exitosa, encoding_resultado

    # Reiniciar variables
    PARPADEO_DETECTADO = False
    CONT_FRAMES_PARPADEO = 0
    captura_exitosa = False
    encoding_resultado = None

    t = threading.Thread(target=abrir_camara)
    t.start()
    t.join()

    if captura_exitosa and encoding_resultado is not None:
        print(" Rostro capturado y enviado.")
        return jsonify({"encoding": encoding_resultado.tolist()})
    else:
        return jsonify({"error": "No se logró capturar un rostro válido."}), 400

if __name__ == '__main__':
    app.run(port=5000)


#esto sirve para ejecutar registrar:   python registrar_gui.py