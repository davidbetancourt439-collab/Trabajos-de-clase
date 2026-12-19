package tareasprogramacionsistemas;

import java.util.Scanner;

public class Funciones {

    // FUNCIÓN que llena el vector y devuelve el número menor
    public static int numeroMenor() {
        Scanner teclado = new Scanner(System.in);
        int vec[] = new int[5];
        int menor = 640000000;

        for (int i = 0; i < 5; i++) {
            System.out.println("Dame un valor:");
            vec[i] = teclado.nextInt();
            System.out.println("vec[" + i + "] = " + vec[i]);

            if (vec[i] < menor) {
                menor = vec[i];
            }
        }

        return menor;
    }

    public static void main(String[] args) {
        int menor;

        menor = numeroMenor(); // llamada a la función

        System.out.println("El número " + menor + " es el menor");
    }
}