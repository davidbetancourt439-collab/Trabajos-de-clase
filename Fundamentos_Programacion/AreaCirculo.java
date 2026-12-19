package tareasprogramacionsistemas;

import java.util.Scanner;

public class AreaCirculo{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el radio r (real positivo): ");
        double r = sc.nextDouble();

        System.out.print("Ingrese la altura h (real positivo): ");
        double h = sc.nextDouble();

        double areaBase = areaCirculo(r);
        double volumen = areaBase * h;

        System.out.println("El volumen del cilindro es: " + volumen);

        sc.close();
    }

    public static double areaCirculo(double r) {
        return Math.PI * r * r;
    }
}