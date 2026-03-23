// Ejercicio 3 — lista de productos estática + filtro por precio + añadir
// Para ejecutar: node ejercicio3.js
// Probar GET: http://localhost:3000/api/products
// Probar GET con filtro: http://localhost:3000/api/products?precioMax=200
// Probar POST con body: { "nombre": "Nuevo producto", "precio": 150 }

const express = require('express');
const app = express();
const PORT = 3000;

app.use(express.json()); // middleware para leer el body en POST

// Lista de productos — al principio es estática, pero la hacemos dinámica
// con un array en memoria para poder añadir productos
let productos = [
    { nombre: 'taza de Star Wars',          precio: 300  },
    { nombre: 'FIFA 22 PS4',                precio: 1000 },
    { nombre: 'Camiseta superheroe',        precio: 100  },
    { nombre: 'Bincha de Piñon fijo',       precio: 200  },
    { nombre: 'Grande de Muzza',            precio: 120  },
    { nombre: 'Botella de Fernet 1 litro',  precio: 220  }
];

// ── GET /api/products ─────────────────────────────────────────────────────────
// Devuelve todos los productos
// Si viene ?precioMax=200 en la URL, filtra los que cuestan <= 200
// req.query recoge los parámetros de la URL que van después del ?

app.get('/api/products', (req, res) => {

    let resultado = productos; // Empezamos con todos los productos

    // Si el cliente mandó ?precioMax=xxx filtramos
    if (req.query.precioMax) {
        const max = parseInt(req.query.precioMax); // Convertimos a número
        resultado = productos.filter(p => p.precio <= max);
        // filter devuelve un nuevo array solo con los que cumplen la condición
    }

    res.json({
        descripcion: 'Productos',
        items: resultado
    });
});

// ── POST /api/products ────────────────────────────────────────────────────────
// Añade un nuevo producto al array
// Body ejemplo: { "nombre": "Nuevo producto", "precio": 150 }

app.post('/api/products', (req, res) => {

    const nuevoProducto = req.body; // Cogemos el producto del body

    productos.push(nuevoProducto); // Lo añadimos al array en memoria

    res.json({
        mensaje: 'Producto agregado correctamente',
        producto: nuevoProducto
    });
});

// ── ARRANCAR SERVIDOR ─────────────────────────────────────────────────────────

app.listen(PORT, () => {
    console.log(`Servidor en http://localhost:${PORT}`);
    console.log(`GET  http://localhost:${PORT}/api/products`);
    console.log(`GET  http://localhost:${PORT}/api/products?precioMax=200`);
    console.log(`POST http://localhost:${PORT}/api/products`);
});
