import requests

GET_URL = "http://localhost:8080/api/rostros"

try:
    print(f"Conectando a {GET_URL}...")
    response = requests.get(GET_URL)

    print(f"Status code: {response.status_code}")
    print(f"Raw response: {response.text}")

    if response.status_code != 200:
        print(f"Error: Código HTTP {response.status_code}")
    elif not response.content:
        print("Error: La respuesta está vacía.")
    else:
        try:
            data = response.json()
            print("JSON cargado correctamente.")
            print("Contenido:")
            for item in data:
                print(f"- Nombre: {item.get('nombre')} | Área: {item.get('area')}")
        except Exception as e:
            print(f"Error procesando JSON: {e}")

except Exception as e:
    print(f"Error al conectar: {e}")
