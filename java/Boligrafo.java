public class Boligrafo {
    private String marca, color, vidaUtil;
    private int vida;
    
    public Boligrafo(String marca, String color, int vida) {
        this.marca = marca;
        this.color = color;
        this.vida = vida;
        this.vidaUtil = "desechable";
    }
    
    public void setVidaUtil(String vidaUtil) {
        this.vidaUtil = vidaUtil;
    }
    
    public void recargaTinta(double cantidad) {
        if(vidaUtil.equals("recargable") && vida == 0) {
            vida = (int)cantidad;
            System.out.println("Recargado");
        } else {
            System.out.println("No recargable");
        }
    }
    
    public void escribir(String mensaje) {
        int tinta = mensaje.length() / 10;
        if(vida >= tinta) {
            vida -= tinta;
            System.out.println("Escrito: " + mensaje);
        }
    }
    
    public void mecanismoApertura() {
        System.out.println("Abre bolígrafo");
    }
    
    public static void main(String[] args) {
        Boligrafo b1 = new Boligrafo("Bic", "azul", 5);
        b1.setVidaUtil("recargable");
        b1.recargaTinta(10);
        b1.escribir("Hola mundo");
        b1.mecanismoApertura();
    }
}

//javac Boligrafo.java
//java Boligrafo

