// Ejercicio 5 — middleware personalizado requestTime
// Para ejecutar: node ejercicio5.js
// Cada vez que hagas una petición verás en la consola la hora en que se hizo

const express = require('express');
const app = express();
const PORT = 3000;

app.use(express.json());

// ── MIDDLEWARE PERSONALIZADO ──────────────────────────────────────────────────
// Un middleware es una función que se ejecuta ANTES de llegar al endpoint
// Recibe req, res, y next
// next() es obligatorio llamarlo para que la petición siga adelante
// Si no llamas a next(), la petición se queda colgada y nunca responde

var requestTime = function (req, res, next) {
    const mensaje = `Request a ${req.baseUrl} ${Date.now()}`;
    // Date.now() devuelve la hora actual en milisegundos (timestamp)
    // req.baseUrl es la ruta base del request
    console.log(mensaje);
    next(); // pasamos al siguiente middleware o al endpoint
};

// Registramos el middleware — app.use() sin ruta lo aplica a TODAS las peticiones
app.use(requestTime);

// ── ENDPOINT ──────────────────────────────────────────────────────────────────

// GET /  →  devuelve objeto con status 200 y mensaje OK
app.get('/', (req, res) => {
    res.json({
        status: 200,
        message: 'Este request/response está OK'
    });
});

// ── ARRANCAR SERVIDOR ─────────────────────────────────────────────────────────

app.listen(PORT, () => {
    console.log(`Servidor en http://localhost:${PORT}`);
    console.log('Cada petición mostrará un timestamp en consola');
});
