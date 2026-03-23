// Ejercicio 2 — rutas básicas con Express
// Para ejecutar: node ejercicio2.js
// Probar con Thunder Client o Postman

const express = require('express');
const app = express();
const PORT = 3000;

app.use(express.json()); // middleware para parsear JSON

// ── RAÍZ ─────────────────────────────────────────────────────────────────────

// GET /  →  mensaje de bienvenida
app.get('/', (req, res) => {
    res.json({ mensaje: 'Bienvenido al sitio' });
});

// ── PRODUCTOS ─────────────────────────────────────────────────────────────────

// GET /productos  →  listado de productos
app.get('/productos', (req, res) => {
    res.json({ mensaje: 'listado de productos' });
});

// POST /productos  →  crear un producto
app.post('/productos', (req, res) => {
    res.json({ mensaje: 'crear un producto' });
});

// PUT /productos  →  actualizar un producto
app.put('/productos', (req, res) => {
    res.json({ mensaje: 'actualizar un producto' });
});

// DELETE /productos  →  borrar un producto
app.delete('/productos', (req, res) => {
    res.json({ mensaje: 'borrar un producto' });
});

// ── USUARIOS ──────────────────────────────────────────────────────────────────

// GET /usuarios  →  listado de usuarios
app.get('/usuarios', (req, res) => {
    res.json({ mensaje: 'listado de usuarios' });
});

// POST /usuarios  →  crear un usuario
app.post('/usuarios', (req, res) => {
    res.json({ mensaje: 'crear un usuario' });
});

// PUT /usuarios  →  actualizar un usuario
app.put('/usuarios', (req, res) => {
    res.json({ mensaje: 'actualizar un usuario' });
});

// DELETE /usuarios  →  borrar un usuario
app.delete('/usuarios', (req, res) => {
    res.json({ mensaje: 'borrar un usuario' });
});

// ── MÉTODO QUE MANEJA TODOS LOS VERBOS ───────────────────────────────────────
// app.all() responde a cualquier método HTTP (GET, POST, PUT, DELETE...)
// El * significa cualquier ruta que no hayamos definido arriba

app.all('*', (req, res) => {
    res.json({
        mensaje: 'Ruta no encontrada',
        metodo: req.method,  // muestra qué verbo usó el cliente
        ruta: req.url        // muestra qué ruta intentó
    });
});

// ── ARRANCAR SERVIDOR ─────────────────────────────────────────────────────────

app.listen(PORT, () => {
    console.log(`Servidor en http://localhost:${PORT}`);
});
