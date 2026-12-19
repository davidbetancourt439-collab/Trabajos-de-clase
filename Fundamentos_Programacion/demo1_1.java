package tareasprogramacionsistemas;

import java.util.Scanner;

public class demo1_1 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        int opcion = 0;

        while (opcion != 3) {
        	System.out.println("█████████████████████████████");
        	System.out.println("█  ⦿ SISTEMA DESPIERTO ⦿    █");
        	System.out.println("█──────────────────────────█");
        	System.out.println("█  ▣ ACCEDER               █");
        	System.out.println("█  ▣ PROTOCOLOS            █");
        	System.out.println("█  ▣ DESCONEXIÓN           █");
        	System.out.println("█████████████████████████████");
        	System.out.print("► INPUT: ");

         

            opcion = teclado.nextInt();
            teclado.nextLine(); 

            if (opcion == 1) {

                String[] preguntas = preguntas();
                String[] opciones = opciones();
                String[] correctas = correctas();

                int puntajeFinal = jugar(teclado, preguntas, opciones, correctas);
                mostrarResultado(puntajeFinal);

            } else if (opcion == 2) {

                mostrarInstrucciones();

            } else if (opcion == 3) {

                System.out.println("Gracias por jugar ");

            } else {

                System.out.println("Opción no válida\n");
            }
        }

        teclado.close();
    }

    public static String[] preguntas() {
        return new String[] {
            "1. ¿Qué capacidad cerebral permite fortalecer conexiones mediante el entrenamiento?",
            "2. ¿Cómo se llama la aplicación de elementos de juego en actividades no lúdicas?",
            "3. ¿Cuál es el lenguaje de programación que estás usando ahora?"
        };
    }

    public static String[] opciones() {
        return new String[] {
            "A) Estancamiento B) Neuroplasticidad C) Scrolling D) Amnesia",
            "A) Gamificación B) Programación C) Redes Sociales D) Lectura",
            "A) Python B) C++ C) Java D) Swift"
        };
    }

    public static String[] correctas() {
        return new String[] { "B", "A", "C" };
    }

    public static int jugar(Scanner teclado, String[] p, String[] o, String[] c) {

        int puntos = 0;
        System.out.println("\n--- DEMO: ¿Quién quiere ser millonario? ---\n");

        for (int i = 0; i < p.length; i++) {

            boolean correcto = false;
            int intento = 0;

            while (!correcto) {
                System.out.println(p[i]);
                System.out.println(o[i]);
                System.out.print("Tu respuesta: ");

                String r = teclado.nextLine().toUpperCase();
                intento++;

                if (r.equals(c[i])) {
                    int puntosPregunta;

                    if (intento == 1)
                        puntosPregunta = 100;
                    else if (intento == 2)
                        puntosPregunta = 50;
                    else if (intento == 3)
                        puntosPregunta = 25;
                    else
                        puntosPregunta = 0;

                    System.out.println("Correcto\n");
                    puntos += puntosPregunta;
                    correcto = true;

                } else {
                    System.out.println("Incorrecto. Inténtalo de nuevo\n");
                }
            }
        }
        return puntos;
    }

    public static void mostrarResultado(int puntos) {
        System.out.println("Puntaje total: " + puntos + "\n");
    }

    public static void mostrarInstrucciones() {
        System.out.println("\n--- INSTRUCCIONES ---");
        System.out.println("1. Responde cada pregunta con A, B, C o D.");
        System.out.println("2. Menos intentos = más puntos.");
        System.out.println("3. El juego continúa hasta acertar.");

    }
}
