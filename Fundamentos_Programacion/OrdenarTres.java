package tareasprogramacionsistemas;

import java.util.Scanner;

public class OrdenarTres {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el primer entero en [-10, 10]: ");
        int a = sc.nextInt();

        System.out.print("Ingrese el segundo entero en [-10, 10]: ");
        int b = sc.nextInt();

        System.out.print("Ingrese el tercer entero en [-10, 10]: ");
        int c = sc.nextInt();

        if (a < -10 || a > 10 || b < -10 || b > 10 || c < -10 || c > 10) {
            System.out.println("Error: todos los valores deben estar en el intervalo [-10, 10].");
            sc.close();
            return;
        }

        int[] ordenados = ordenarTres(a, b, c);
        System.out.println(ordenados[0] + " " + ordenados[1] + " " + ordenados[2]);

        sc.close();
    }

    public static int[] ordenarTres(int a, int b, int c) {
        if (a > b) { int t = a; a = b; b = t; }
        if (b > c) { int t = b; b = c; c = t; }
        if (a > b) { int t = a; a = b; b = t; }
        return new int[]{a, b, c};
    }
}