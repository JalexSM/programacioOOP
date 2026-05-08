package pasovalorreferencia;

public class Pasovalor {

    public void ejemploValorReferencia() {

        // Paso por valor
        int num = 10;

        cambiarNumero(num);

        System.out.println("Fuera del método: " + num);

        System.out.println();

        // Paso por referencia usando arreglo
        int[] datos = {20};

        cambiarArreglo(datos);

        System.out.println("Fuera del método: " + datos[0]);
    }

    // Paso por valor
    public void cambiarNumero(int numero) {

        numero = 50;

        System.out.println("Dentro del método (valor): " + numero);
    }

    // Paso por referencia
    public void cambiarArreglo(int[] arreglo) {

        arreglo[0] = 100;

        System.out.println("Dentro del método (referencia): " + arreglo[0]);
    }

}
