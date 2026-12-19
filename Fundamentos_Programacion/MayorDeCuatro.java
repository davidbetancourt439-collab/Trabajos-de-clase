package tareasprogramacionsistemas;

import java.util.Scanner;

public class MayorDeCuatro {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[4];

        for (int i = 0; i < 4; i++) {
            System.out.print("Ingrese un entero en [-10, 10]: ");
            numeros[i] = sc.nextInt();

            if (numeros[i] < -10 || numeros[i] > 10) {
                System.out.println("Error: valor fuera del intervalo [-10, 10].");
                sc.close();
                return;
            }
        }

        int mayor = mayorDeCuatro(numeros);
        System.out.println("El mayor es: " + mayor);

        sc.close();
    }

    public static int mayorDeCuatro(int[] num) {
        int mayor = num[0];
        for (int i = 1; i < num.length; i++) {
            if (num[i] > mayor) {
                mayor = num[i];
            }
        }
        return mayor;
    }
}