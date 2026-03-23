// Ejercicio 4 — API Modular con express.Router()
// Para ejecutar: node ejercicio4.js
// express.Router() permite separar las rutas en módulos independientes
// Es como dividir el código en trozos más organizados

const express = require('express');
const app = express();
const PORT = 3000;

app.use(express.json()); // middleware para leer JSON del body

// ── ARRAY DE PRODUCTOS EN MEMORIA ─────────────────────────────────────────────
// Como no usamos archivo JSON aquí, los productos viven en este array
// Se resetean cada vez que reinicias el servidor

let productos = [
    { id: 1, nombre: 'Producto de ejemplo', precio: 10.00 }
];

// ── ROUTER DE HOME ────────────────────────────────────────────────────────────
// express.Router() crea un mini-servidor de rutas independiente
// Luego lo conectamos al servidor principal con app.use()

const homeRouter = express.Router();

// GET /  →  responde con status OK y muestra los query params en consola
homeRouter.get('/', (req, res) => {
    console.log('Query params recibidos:', req.query);
    // req.query recoge lo que va después del ? en la URL
    // Ejemplo: /?nombre=alvaro  →  req.query = { nombre: 'alvaro' }
    res.json({
        status: 'OK',
        pagina: 'Home',
        metodo: 'GET'
    });
});

// POST /  →  responde con status OK y muestra el body en consola
homeRouter.post('/', (req, res) => {
    console.log('Body recibido:', req.body);
    // req.body contiene el JSON que mandó el cliente
    res.json({
        status: 'OK',
        pagina: 'Home',
        metodo: 'POST'
    });
});

// ── ROUTER DE PRODUCTOS ───────────────────────────────────────────────────────

const productosRouter = express.Router();

// GET /productos  →  devuelve todos los productos del array
productosRouter.get('/', (req, res) => {
    res.json({
        status: 'OK',
        pagina: 'Productos',
        metodo: 'GET',
        productos: productos
    });
});

// POST /productos  →  añade un nuevo producto con ID único
productosRouter.post('/', (req, res) => {
    const nuevo = req.body;

    // Generamos ID único: el más alto existente + 1
    nuevo.id = productos.length > 0
        ? Math.max(...productos.map(p => p.id)) + 1
        : 1;

    productos.push(nuevo);

    res.status(201).json({
        status: 'OK',
        pagina: 'Productos',
        metodo: 'POST',
        producto: nuevo
    });
});

// PUT /productos/:id  →  actualiza un producto por su id
productosRouter.put('/:id', (req, res) => {
    const id      = parseInt(req.params.id);
    const indice  = productos.findIndex(p => p.id === id);

    if (indice === -1) {
        return res.status(404).json({ error: 'Producto no encontrado' });
    }

    // Mezclamos los datos actuales con los nuevos
    productos[indice] = { ...productos[indice], ...req.body };

    res.json({
        status: 'OK',
        pagina: 'Productos',
        metodo: 'PUT',
        producto: productos[indice]
    });
});

// DELETE /productos/:id  →  elimina un producto por su id
productosRouter.delete('/:id', (req, res) => {
    const id     = parseInt(req.params.id);
    const indice = productos.findIndex(p => p.id === id);

    if (indice === -1) {
        return res.status(404).json({ error: 'Producto no encontrado' });
    }

    const eliminado = productos.splice(indice, 1)[0];

    res.json({
        status: 'OK',
        pagina: 'Productos',
        metodo: 'DELETE',
        producto: eliminado
    });
});

// ── CONECTAR LOS ROUTERS AL SERVIDOR PRINCIPAL ────────────────────────────────
// app.use('/ruta', router) monta el router en esa ruta
// Todo lo que está en homeRouter queda bajo /
// Todo lo que está en productosRouter queda bajo /productos

app.use('/', homeRouter);
app.use('/productos', productosRouter);

// ── ARRANCAR SERVIDOR ─────────────────────────────────────────────────────────

app.listen(PORT, () => {
    console.log(`Servidor en http://localhost:${PORT}`);
    console.log(`GET    http://localhost:${PORT}/`);
    console.log(`POST   http://localhost:${PORT}/`);
    console.log(`GET    http://localhost:${PORT}/productos`);
    console.log(`POST   http://localhost:${PORT}/productos`);
    console.log(`PUT    http://localhost:${PORT}/productos/:id`);
    console.log(`DELETE http://localhost:${PORT}/productos/:id`);
});
