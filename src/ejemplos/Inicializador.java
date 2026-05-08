package ejemplos;

public class Inicializador {
    String nombre;
    {
        nombre = "Alexander";
        System.out.println("Inicializador de bloque ejecutado");
    }
    public void mostrarNombre() {
        System.out.println("Nombre: " + nombre);
    }
}
