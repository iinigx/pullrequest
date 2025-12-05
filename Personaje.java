public class Personaje {
     private String nom;
    private int dinero;
     public Personaje(String nom, int dinero) {
        this.nom = nom;
        this.dinero = dinero;
    }
    public void mostrarInfo() {
        System.out.println(nom + " tiene " + dinero + "$.");
    }
    public static void main(String[] args) {
        Personaje jugador = new Personaje("Trevor", 500);
        jugador.mostrarInfo();
    }
    public class Main {
    public static void main(String[] args) {

        String nombre = "Trevor";
        int cantidad = 100;

        // Llamar al método de la otra clase:
        gestiondinero.gastarDinero(nombre, cantidad);
    }
}
}