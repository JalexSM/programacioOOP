package ejemplos;

public class Typecasting {
	
    private int numeroEntero;
    private double numeroDecimal;

    // Constructor
    public Typecasting(int numeroEntero, double numeroDecimal) {
        this.numeroEntero = numeroEntero;
        this.numeroDecimal = numeroDecimal;
    }

    // Widening casting (automático)
    public double convertirA_Double() {
        double resultado = numeroEntero; // int → double
        return resultado;
    }

    // Narrowing casting (manual)
    public int convertirA_Int() {
        int resultado = (int) numeroDecimal; // double → int
        return resultado;
    }

    // Mostrar resultados
    public void mostrarResultados() {
        System.out.println("Número entero original: " + numeroEntero);
        System.out.println("Convertido a double: " + convertirA_Double());

        System.out.println("Número decimal original: " + numeroDecimal);
        System.out.println("Convertido a int: " + convertirA_Int());
    }	
	

}
