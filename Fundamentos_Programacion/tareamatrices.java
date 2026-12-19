package tareasprogramacionsistemas;

import java.util.Scanner;

public class tareamatrices {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese el número de casillas: ");
        int n = teclado.nextInt();

        long total = sumaGranos(n);

        System.out.println("Total de granos: " + total);

        teclado.close();
    }

    public static long sumaGranos(int n) {

        if (n == 1) {
            return 1; 
        } else {
            return (long)Math.pow(2, n - 1) + sumaGranos(n - 1);
        }
    }
}