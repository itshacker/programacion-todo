package java4; // Pertenece a la carpeta java4

import java.io.BufferedReader; // Para leer el archivo línea a línea
import java.io.FileReader;     // Para abrir el archivo de texto
import java.io.IOException;    // Para manejar errores de lectura de archivo
import java.util.ArrayList;    // Lista dinámica donde guardamos los objetos

// Clase que gestiona el inventario completo del jugador
// Lee el JSON, almacena los objetos y permite consultarlos y modificarlos
public class InventarioJugador {

    // ─── ATRIBUTO ─────────────────────────────────────────────────────────────

    // Lista donde se almacenan todos los objetos del inventario
    // Usamos ArrayList porque puede crecer y encogerse cuando añadimos o eliminamos objetos
    private ArrayList<ObjetoInventario> inventario;

    // ─── CONSTRUCTOR ─────────────────────────────────────────────────────────

    // Recibe el nombre del archivo JSON y lo lee al construirse
    public InventarioJugador(String archivo) {
        inventario = new ArrayList<>(); // Inicializamos la lista vacía
        cargarJSON(archivo);            // Leemos el JSON y rellenamos la lista
    }

    // ─── LECTOR DE JSON MANUAL ───────────────────────────────────────────────

    // Java no trae ninguna librería estándar para leer JSON, así que lo parsemos
    // a mano. El truco es: leemos todo el archivo como un String y luego buscamos
    // los campos de cada objeto con indexOf() y substring()
    private void cargarJSON(String archivo) {
        StringBuilder sb = new StringBuilder(); // Acumula todo el texto del archivo

        try {
            BufferedReader br = new BufferedReader(new FileReader(archivo));
            String linea;
            // Leemos línea a línea hasta que no haya más (readLine devuelve null al acabar)
            while ((linea = br.readLine()) != null) {
                sb.append(linea); // Juntamos todo en un solo String
            }
            br.close(); // Cerramos el archivo

        } catch (IOException e) {
            // Si el archivo no existe o no se puede abrir, avisamos y salimos
            System.out.println("Error al leer el archivo: " + e.getMessage());
            return;
        }

        String contenido = sb.toString(); // El JSON completo como String

        // El JSON es un array de objetos: [ {...}, {...}, {...} ]
        // Cada objeto empieza con { y termina con }
        // Recorremos buscando llaves de apertura y cierre
        int pos = 0; // Posición actual en el String
        while (true) {
            int inicio = contenido.indexOf('{', pos); // Buscamos la próxima llave {
            if (inicio == -1) break;                  // Si no hay más {, hemos terminado

            int fin = contenido.indexOf('}', inicio); // Buscamos el } que cierra ese objeto
            if (fin == -1) break;                     // Si no hay } algo está mal, paramos

            // Extraemos el texto entre { y } (el objeto JSON individual)
            String bloque = contenido.substring(inicio + 1, fin);

            // Parseamos cada campo del bloque con un método auxiliar
            String nombre     = extraerTexto(bloque, "nombre");
            String categoria  = extraerTexto(bloque, "categoria");
            String contenedor = extraerTexto(bloque, "contenedor");
            int    usos       = extraerEntero(bloque, "usos");
            String elemento   = extraerTexto(bloque, "elemento");  // Puede ser null
            int    energia    = extraerEntero(bloque, "energia");

            // Creamos el objeto y lo añadimos a la lista
            ObjetoInventario obj = new ObjetoInventario(nombre, categoria, contenedor, usos, elemento, energia);
            inventario.add(obj);

            pos = fin + 1; // Avanzamos para buscar el siguiente objeto
        }
    }

    // Extrae el valor de texto de un campo JSON: "campo": "valor"
    // Devuelve null si el valor es null en el JSON
    private String extraerTexto(String bloque, String campo) {
        // Buscamos: "campo":
        String clave = "\"" + campo + "\"";
        int idx = bloque.indexOf(clave);
        if (idx == -1) return null; // El campo no existe

        // Avanzamos hasta después de los dos puntos
        int dospuntos = bloque.indexOf(':', idx);
        if (dospuntos == -1) return null;

        // Saltamos espacios en blanco tras los dos puntos
        int inicio = dospuntos + 1;
        while (inicio < bloque.length() && bloque.charAt(inicio) == ' ') inicio++;

        // Si lo que sigue es "null" en el JSON, devolvemos null de Java
        if (bloque.startsWith("null", inicio)) return null;

        // Si no es null, el valor está entre comillas: buscamos la primera " y la segunda "
        int q1 = bloque.indexOf('"', inicio);     // Primera comilla de apertura
        int q2 = bloque.indexOf('"', q1 + 1);     // Primera comilla de cierre
        if (q1 == -1 || q2 == -1) return null;

        return bloque.substring(q1 + 1, q2); // Devolvemos el texto entre comillas
    }

    // Extrae el valor entero de un campo JSON: "campo": 5
    private int extraerEntero(String bloque, String campo) {
        String clave = "\"" + campo + "\"";
        int idx = bloque.indexOf(clave);
        if (idx == -1) return 0;

        int dospuntos = bloque.indexOf(':', idx);
        if (dospuntos == -1) return 0;

        // Saltamos espacios
        int inicio = dospuntos + 1;
        while (inicio < bloque.length() && bloque.charAt(inicio) == ' ') inicio++;

        // Leemos dígitos consecutivos hasta que haya un carácter que no sea número
        int fin = inicio;
        while (fin < bloque.length() && Character.isDigit(bloque.charAt(fin))) fin++;

        if (inicio == fin) return 0; // No había dígitos

        return Integer.parseInt(bloque.substring(inicio, fin)); // Convertimos a int
    }

    // ─── MÉTODOS PRINCIPALES ─────────────────────────────────────────────────

    // BUSCAR POR ENERGÍA: devuelve los objetos cuya energía por uso sea <= maxEnergia
    public ArrayList<ObjetoInventario> buscarPorEnergia(int maxEnergia) {
        ArrayList<ObjetoInventario> resultado = new ArrayList<>();

        for (int i = 0; i < inventario.size(); i++) {         // Recorremos todo el inventario
            ObjetoInventario obj = inventario.get(i);
            if (obj.getEnergia() <= maxEnergia) {             // Si su energía cumple el límite
                resultado.add(obj);                           // Lo añadimos al resultado
            }
        }
        return resultado; // Devolvemos la lista filtrada (puede estar vacía)
    }

    // USAR OBJETO: reduce los usos en 1, o elimina el objeto si llega a 0
    // Parámetro elemento es opcional (pasa null si no quieres filtrar por elemento)
    public boolean usarObjeto(String nombre, String elemento) {
        for (int i = 0; i < inventario.size(); i++) {
            ObjetoInventario obj = inventario.get(i);

            // Comprobamos que el nombre coincida
            if (!obj.getNombre().equals(nombre)) continue;

            // Si se especificó elemento, también tiene que coincidir
            if (elemento != null && !elemento.equals(obj.getElemento())) continue;

            // Encontramos el objeto — ahora reducimos usos
            if (obj.getUsos() <= 1) {
                // Solo quedaba 1 uso (o menos): eliminamos el objeto del inventario
                inventario.remove(i);
            } else {
                // Quedan varios usos: simplemente reducimos en 1
                obj.setUsos(obj.getUsos() - 1);
            }
            return true; // Operación correcta
        }
        return false; // No se encontró ningún objeto con ese nombre (y elemento si se pasó)
    }

    // CONSULTAR USOS: cuenta el total de usos que cumplen los criterios
    // Todos los parámetros son opcionales (pasa null para ignorarlos)
    public int consultarUsos(String nombre, String categoria, String elemento) {
        int total = 0; // Acumulador de usos

        for (int i = 0; i < inventario.size(); i++) {
            ObjetoInventario obj = inventario.get(i);

            // Si se especificó nombre y NO coincide, saltamos este objeto
            if (nombre != null && !obj.getNombre().equals(nombre)) continue;

            // Si se especificó categoria y NO coincide, saltamos
            if (categoria != null && !obj.getCategoria().equals(categoria)) continue;

            // Si se especificó elemento y NO coincide, saltamos
            if (elemento != null && !elemento.equals(obj.getElemento())) continue;

            // Si pasó todos los filtros, sumamos sus usos al total
            total += obj.getUsos();
        }
        return total;
    }

    // ESTRATEGIA SOBRECARGA: encuentra la categoría con más energía total posible
    // y devuelve todos los objetos de esa categoría
    public ArrayList<ObjetoInventario> estrategiaSobrecarga() {

        // Primero averiguamos qué categorías distintas existen en el inventario
        ArrayList<String> categorias = new ArrayList<>();
        for (int i = 0; i < inventario.size(); i++) {
            String cat = inventario.get(i).getCategoria();
            boolean yaEsta = false;
            // Comprobamos si esta categoría ya la tenemos en la lista
            for (int j = 0; j < categorias.size(); j++) {
                if (categorias.get(j).equals(cat)) {
                    yaEsta = true;
                    break;
                }
            }
            if (!yaEsta) categorias.add(cat); // Si no estaba, la añadimos
        }

        // Para cada categoría calculamos la energía total (usos * energia de cada objeto)
        String mejorCategoria = null; // Guardará el nombre de la categoría ganadora
        int maxEnergia = -1;          // Guardará la energía máxima encontrada

        for (int i = 0; i < categorias.size(); i++) {
            String cat = categorias.get(i);
            int energiaTotal = 0;

            // Sumamos usos*energia de todos los objetos de esta categoría
            for (int j = 0; j < inventario.size(); j++) {
                ObjetoInventario obj = inventario.get(j);
                if (obj.getCategoria().equals(cat)) {
                    energiaTotal += obj.getUsos() * obj.getEnergia(); // Energía total de este objeto
                }
            }

            // Si esta categoría supera el máximo actual, la guardamos como ganadora
            if (energiaTotal > maxEnergia) {
                maxEnergia = energiaTotal;
                mejorCategoria = cat;
            }
        }

        // Ahora recogemos todos los objetos de la categoría ganadora
        ArrayList<ObjetoInventario> resultado = new ArrayList<>();
        if (mejorCategoria != null) {
            for (int i = 0; i < inventario.size(); i++) {
                if (inventario.get(i).getCategoria().equals(mejorCategoria)) {
                    resultado.add(inventario.get(i));
                }
            }
        }
        return resultado; // Devolvemos los objetos de la mejor categoría
    }

    // Muestra todo el inventario por pantalla (útil para debug y pruebas)
    public void mostrarInventario() {
        if (inventario.isEmpty()) {
            System.out.println("  El inventario está vacío.");
            return;
        }
        for (int i = 0; i < inventario.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + inventario.get(i));
        }
    }
}
