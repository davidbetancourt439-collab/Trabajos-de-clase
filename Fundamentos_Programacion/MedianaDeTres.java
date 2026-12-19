package tareasprogramacionsistemas;
import java.util.Scanner;

public class MedianaDeTres {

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

        int mediana = medianaDeTres(a, b, c);
        System.out.println("La mediana es: " + mediana);

        sc.close();
    }

    public static int medianaDeTres(int a, int b, int c) {
        if (a >= b) {
            if (b >= c) return b;
            else if (a <= c) return a;
            else return c;
        } else {
            if (a >= c) return a;
            else if (b <= c) return b;
            else return c;
        }
    }
}