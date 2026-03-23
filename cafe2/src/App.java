public class App {
    public static void main(String[] args) { // Método principal, punto de entrada del programa
        Maquina m = new Maquina("AULA-estudio"); // Creamos una máquina con número de serie AULA-estudio
        m.menu(); // Arrancamos el menú interactivo de la máquina
    }
}
cd "C:\Users\Usuario\Desktop\nuevo\cafe2\src"
javac Cafe.java Maquina.java App.java
java App