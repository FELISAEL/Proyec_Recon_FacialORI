const express = require('express');
const { exec } = require('child_process');
const axios = require('axios'); // Usamos axios para consumir tu backend Spring Boot
const app = express();
const port = 3000;

app.use((req, res, next) => {
    res.header("Access-Control-Allow-Origin", "*");
    res.header("Access-Control-Allow-Methods", "GET, POST");
    res.header("Access-Control-Allow-Headers", "Content-Type");
    next();
});

app.use(express.json()); // Permitir recibir JSON

// Ejecutar reconocimiento facial
function ejecutarReconocimiento(rol, res) {
    exec('start python reconocimiento.py', (error, stdout, stderr) => {
        if (error) {
            console.error(`❌ Error ejecutando reconocimiento.py para ${rol}: ${error.message}`);
            res.status(500).send('Error ejecutando reconocimiento facial.');
            return;
        }
        if (stderr) {
            console.warn(`⚠️ Stderr: ${stderr}`);
        }
        console.log(`✔ Reconocimiento facial ejecutado correctamente (${rol}).`);
        res.send(`✔ Reconocimiento facial (${rol}) iniciado correctamente.`);
    });
}

// Ruta para Gerente
app.get('/gerente', (req, res) => {
    ejecutarReconocimiento('Gerente', res);
});

// Ruta para Empleado
app.get('/empleado', (req, res) => {
    ejecutarReconocimiento('Empleado', res);
});

// Ruta para validar login administrador
app.post('/login-admin', async (req, res) => {
    const { usuario, contrasena } = req.body;

    if (!usuario || !contrasena) {
        return res.status(400).send('Usuario y contraseña requeridos.');
    }

    try {
        const response = await axios.post('http://localhost:8080/api/administradores/login', {
            usuario: usuario,
            contrasena: contrasena
        });

        if (response.status === 200) {
            console.log(`✅ Login exitoso para admin ${usuario}`);
            res.status(200).send('Acceso concedido');
        } else {
            console.log(`❌ Acceso denegado para ${usuario}`);
            res.status(401).send('Usuario o contraseña incorrectos');
        }
    } catch (error) {
        console.error(`❌ Error al conectar a backend: ${error.message}`);
        res.status(500).send('Error de conexión con backend');
    }
});

// Ruta de prueba conexión
app.get('/', (req, res) => {
    res.send('✔ Node.js API activa.');
});

// este codigo para ejecutar : node server.js

// Iniciar servidor
app.listen(port, () => {
    console.log(`🚀 Servidor escuchando en http://localhost:${port}`);
});
