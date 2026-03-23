// Ejercicio 6 — CRUD completo con películas.json
// Exactamente igual que el bloqueC.js del examen pero con películas
// Para ejecutar: node ejercicio6.js

const express = require('express');
const fs      = require('fs');
const path    = require('path');

const app  = express();
const PORT = 3000;

app.use(express.json()); // middleware para parsear JSON del body

// Ruta al archivo películas.json (misma carpeta que este archivo)
const ARCHIVO = path.join(__dirname, 'peliculas.json');

// ── FUNCIONES AUXILIARES ──────────────────────────────────────────────────────

function leerPeliculas() {
    const contenido = fs.readFileSync(ARCHIVO, 'utf-8');
    return JSON.parse(contenido);
}

function guardarPeliculas(peliculas) {
    fs.writeFileSync(ARCHIVO, JSON.stringify(peliculas, null, 2), 'utf-8');
}

// ── GET /peliculas ────────────────────────────────────────────────────────────
// Devuelve todas las películas del archivo

app.get('/peliculas', (req, res) => {
    const peliculas = leerPeliculas();
    res.json(peliculas);
});

// ── POST /peliculas ───────────────────────────────────────────────────────────
// Añade una nueva película y devuelve TODAS las películas actualizadas
// Body ejemplo: { "titulo": "Matrix", "año": 1999 }

app.post('/peliculas', (req, res) => {
    const peliculas    = leerPeliculas();
    const nuevaPelicula = req.body;

    // ID único: el más alto existente + 1
    nuevaPelicula.id = peliculas.length > 0
        ? Math.max(...peliculas.map(p => p.id)) + 1
        : 1;

    peliculas.push(nuevaPelicula);
    guardarPeliculas(peliculas);

    // El enunciado dice que hay que mostrar TODAS las películas tras añadir
    res.status(201).json(peliculas);
});

// ── PUT /peliculas/:id ────────────────────────────────────────────────────────
// Actualiza una película por su id
// Body ejemplo: { "titulo": "El señor de los anillos: versión extendida" }

app.put('/peliculas/:id', (req, res) => {
    const peliculas = leerPeliculas();
    const id        = parseInt(req.params.id);
    const indice    = peliculas.findIndex(p => p.id === id);

    if (indice === -1) {
        return res.status(404).json({ error: 'Película no encontrada' });
    }

    // Spread: mezclamos los datos actuales con los nuevos
    peliculas[indice] = { ...peliculas[indice], ...req.body };

    guardarPeliculas(peliculas);
    res.json(peliculas[indice]);
});

// ── DELETE /peliculas/:id ─────────────────────────────────────────────────────
// Elimina una película por su id

app.delete('/peliculas/:id', (req, res) => {
    const peliculas = leerPeliculas();
    const id        = parseInt(req.params.id);
    const indice    = peliculas.findIndex(p => p.id === id);

    if (indice === -1) {
        return res.status(404).json({ error: 'Película no encontrada' });
    }

    const eliminada = peliculas.splice(indice, 1)[0];
    guardarPeliculas(peliculas);

    res.json({ mensaje: 'Película eliminada', pelicula: eliminada });
});

// ── ARRANCAR SERVIDOR ─────────────────────────────────────────────────────────

app.listen(PORT, () => {
    console.log(`Servidor en http://localhost:${PORT}`);
    console.log(`GET    http://localhost:${PORT}/peliculas`);
    console.log(`POST   http://localhost:${PORT}/peliculas`);
    console.log(`PUT    http://localhost:${PORT}/peliculas/:id`);
    console.log(`DELETE http://localhost:${PORT}/peliculas/:id`);
});
