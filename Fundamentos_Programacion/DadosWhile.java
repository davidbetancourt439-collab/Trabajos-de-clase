package tareasprogramacionsistemas;

import java.util.Scanner;

public class DadosWhile {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite un número entero positivo n: ");
        int n = teclado.nextInt();

        if (n <= 0) {
            System.out.println("n debe ser positivo.");
            teclado.close();
            return;
        }

        int i = 1;             
        int cantidadPares = 0;  
        while (i <= n) {
            if (i % 2 == 0) {   
                cantidadPares++;
            }
            i++;                
        }

        System.out.println("Cantidad de números pares entre 1 y " + n + ": " + cantidadPares);

        
    }
}