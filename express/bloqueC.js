// ╔══════════════════════════════════════════════════════════════════════╗
// ║                                                                      ║
// ║   BLOQUE C — EXAMEN EXPRESS                                         ║
// ║                                                                      ║
// ║  - Levantar servidor en puerto 5000                                  ║
// ║  - Middleware para parsear JSON                                      ║
// ║  - GET    /carta         → devolver todos los platos                 ║
// ║  - POST   /carta         → añadir un nuevo plato                     ║
// ║  - PUT    /carta/:id     → actualizar un plato por su id             ║
// ║  - DELETE /carta/:id     → eliminar un plato por su id               ║
// ║                                                                      ║
// ╚══════════════════════════════════════════════════════════════════════╝


// ── IMPORTACIONES ────────────────────────────────────────────────────────────

const express = require('express'); // Importamos Express para crear el servidor
const fs      = require('fs');      // fs = file system, para leer y escribir archivos
const path    = require('path');    // path nos ayuda a construir rutas de archivos

// ── CONFIGURACIÓN BÁSICA ─────────────────────────────────────────────────────

const app  = express();  // Creamos la aplicación Express
const PORT = 5000;       // Puerto donde escuchará el servidor

// MIDDLEWARE: le decimos a Express que convierta automáticamente
// el body de las peticiones de texto JSON a objeto JavaScript
// Sin esto, req.body sería undefined en POST y PUT
app.use(express.json());

// Ruta al archivo carta.json (está en la misma carpeta que este archivo)
const ARCHIVO_CARTA = path.join(__dirname, 'carta.json');

// ── FUNCIÓN AUXILIAR: leer y escribir el JSON ─────────────────────────────────

// Leer el archivo y devolver el array de platos
// Usamos esta función en todos los endpoints para tener siempre los datos frescos
function leerCarta() {
    const contenido = fs.readFileSync(ARCHIVO_CARTA, 'utf-8'); // Leemos el archivo como texto
    return JSON.parse(contenido); // Convertimos el texto JSON a array de objetos JS
}

// Guardar el array en el archivo (sobreescribe todo el archivo)
function guardarCarta(carta) {
    // JSON.stringify convierte el array a texto JSON
    // El 2 del final es para que quede con sangría bonita (no es obligatorio)
    fs.writeFileSync(ARCHIVO_CARTA, JSON.stringify(carta, null, 2), 'utf-8');
}


// ── ENDPOINTS ────────────────────────────────────────────────────────────────


// ── GET /carta ───────────────────────────────────────────────────────────────
// Devuelve TODOS los platos de la carta
// Uso: abrir el navegador en http://localhost:5000/carta
// O hacer: GET http://localhost:5000/carta  en Postman/Thunder Client

app.get('/carta', (req, res) => {

    const carta = leerCarta(); // Leemos el archivo y obtenemos el array

    res.json(carta); // Enviamos el array como respuesta en formato JSON
    // res.json() automáticamente pone el header Content-Type: application/json
});


// ── POST /carta ───────────────────────────────────────────────────────────────
// Añade un nuevo plato a la carta
// Hay que mandarle en el body un JSON con los datos del plato:
// { "nombre": "Gazpacho", "precio": 7.00, "categoria": "entrante" }

app.post('/carta', (req, res) => {

    const carta     = leerCarta();  // Leemos los platos actuales
    const nuevoPlato = req.body;    // req.body contiene el JSON que mandó el cliente

    // Generamos un ID único para el nuevo plato
    // Buscamos el ID más alto que ya existe y le sumamos 1
    // Si la carta está vacía, empezamos desde 1
    const nuevoId = carta.length > 0
        ? Math.max(...carta.map(p => p.id)) + 1
        : 1;

    // Añadimos el id al objeto que nos mandaron
    nuevoPlato.id = nuevoId;

    carta.push(nuevoPlato);  // Añadimos el nuevo plato al array
    guardarCarta(carta);     // Guardamos el array actualizado en el archivo

    // Respondemos con el plato creado y código 201 (Created)
    // 201 significa "se creó algo nuevo", es más correcto que 200 para POST
    res.status(201).json(nuevoPlato);
});


// ── PUT /carta/:id ────────────────────────────────────────────────────────────
// Actualiza un plato existente por su id
// :id es un parámetro de ruta — si haces PUT /carta/3, req.params.id será "3"
// Hay que mandarle en el body los campos que quieres cambiar:
// { "nombre": "Gazpacho andaluz" }

app.put('/carta/:id', (req, res) => {

    const carta = leerCarta();

    // req.params.id llega como STRING, necesitamos convertirlo a NUMBER con parseInt
    const id = parseInt(req.params.id);

    // Buscamos el índice del plato con ese id en el array
    const indice = carta.findIndex(p => p.id === id);
    // findIndex devuelve -1 si no lo encuentra

    if (indice === -1) {
        // No existe ningún plato con ese id — respondemos con error 404 (Not Found)
        return res.status(404).json({ error: 'Plato no encontrado' });
    }

    // Actualizamos el plato: mezclamos el plato actual con los datos nuevos
    // El operador spread (...) copia todas las propiedades
    // Los datos de req.body sobreescriben los que ya existían con el mismo nombre
    carta[indice] = { ...carta[indice], ...req.body };

    guardarCarta(carta); // Guardamos el archivo con el plato actualizado

    res.json(carta[indice]); // Devolvemos el plato ya actualizado
});


// ── DELETE /carta/:id ─────────────────────────────────────────────────────────
// Elimina un plato por su id
// Uso: DELETE http://localhost:5000/carta/3

app.delete('/carta/:id', (req, res) => {

    const carta = leerCarta();

    const id = parseInt(req.params.id); // Convertimos el id de string a número

    // Buscamos el índice del plato a eliminar
    const indice = carta.findIndex(p => p.id === id);

    if (indice === -1) {
        // No existe ese plato — error 404
        return res.status(404).json({ error: 'Plato no encontrado' });
    }

    // splice(indice, 1) elimina 1 elemento en la posición indicada
    const platoEliminado = carta.splice(indice, 1)[0]; // Guardamos lo que eliminamos

    guardarCarta(carta); // Guardamos el archivo sin ese plato

    // Devolvemos el plato eliminado para confirmar qué se borró
    res.json({ mensaje: 'Plato eliminado', plato: platoEliminado });
});


// ── ARRANCAR EL SERVIDOR ──────────────────────────────────────────────────────

// app.listen arranca el servidor en el puerto indicado
// El callback (función) se ejecuta cuando el servidor está listo
app.listen(PORT, () => {
    console.log(`Servidor corriendo en http://localhost:${PORT}`);
    console.log('Endpoints disponibles:');
    console.log(`  GET    http://localhost:${PORT}/carta`);
    console.log(`  POST   http://localhost:${PORT}/carta`);
    console.log(`  PUT    http://localhost:${PORT}/carta/:id`);
    console.log(`  DELETE http://localhost:${PORT}/carta/:id`);
});
