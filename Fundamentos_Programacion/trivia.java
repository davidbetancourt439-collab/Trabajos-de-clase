package tareasprogramacionsistemas;

import java.util.Scanner;

public class trivia {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        int opcion = 0;
        int puntajeGlobal = 0; 

        boolean historiaJugada = false;
        boolean cienciaJugada = false;
        boolean matematicasJugada = false;
        boolean entretenimientoJugada = false;

        while (opcion != 3) {
            System.out.println("-----------------------------");
            System.out.println("----SELECCIONE UNA DE LAS OPCIONES------");
            System.out.println("──────────────────────────");
            System.out.println("------*1. ACCEDER---------------");
            System.out.println("------*2. INSTRUCCIONES------------");
            System.out.println("------*3. SALIR--------------");
            System.out.println("---------------------------------");
            System.out.print(" ·OPCIÓN: ");

            opcion = teclado.nextInt();
            teclado.nextLine(); 

            if (opcion == 1) {
                
                System.out.println("\n---------------------------------");
                System.out.println("--- SELECCIONA UNA CATEGORÍA ---");
                System.out.println("1. Historia");
                System.out.println("2. Ciencia");
                System.out.println("3. Matemáticas");
                System.out.println("4. Entretenimiento");
                System.out.println("5. Aleatorio");
                System.out.println("---------------------------------");
                System.out.print(" ·CATEGORÍA: ");
                
                int categoria = teclado.nextInt();
                teclado.nextLine(); 
                
                if (categoria == 5) {
                    categoria = (int) (Math.random() * 4) + 1;
                    System.out.println("\n[Modo Aleatorio Activo]");
                }

                String[][] preguntas = null;
                String[] correctas = null;
                boolean categoriaYaJugada = false;

                switch (categoria) {
                    case 1:
                        if (historiaJugada) {
                            categoriaYaJugada = true;
                        } else {
                            System.out.println("\t HISTORIA");
                            preguntas = preguntasHistoria(); 
                           correctas = new String[] { "B","C","C","B","C","B","C","B","C","B" };
                            historiaJugada = true; 
                        }
                        break;
                    case 2:
                        if (cienciaJugada) {
                            categoriaYaJugada = true;
                        } else {
                            System.out.println("\t CIENCIA");
                            preguntas = preguntasCiencia(); 
                            correctas = new String[] { "C","B","B","A","C","C","B","B","B","C" };
                            cienciaJugada = true; 
                        }
                        break;
                    case 3:
                        if (matematicasJugada) {
                            categoriaYaJugada = true;
                        } else {
                            System.out.println(">\t MATEMÁTICAS");
                            preguntas = preguntasMatematicas();
                            correctas = new String[] { "A","C","B","C","B","A","C","C","A","B" };
                            
                            matematicasJugada = true; 
                        }
                        break;
                    case 4:
                        if (entretenimientoJugada) {
                            categoriaYaJugada = true;
                        } else {
                            System.out.println(">\t ENTRETENIMIENTO");
                            preguntas = preguntasEntretenimiento();
                            
                            entretenimientoJugada = true; 
                        }
                        break;
                    default:
                        categoriaYaJugada = true;
                        break;
                }

                if (!categoriaYaJugada) {
                    int puntajeFinal = jugar(teclado, preguntas, correctas, 0, 0);
                    puntajeGlobal += puntajeFinal; 
                    mostrarResultado(puntajeFinal);
                } else if (categoria >= 1 && categoria <= 4) {
                    System.out.println("\n[AVISO] Ya has jugado esta categoría. ¡Selecciona una diferente!\n");
                } else {
                    System.out.println("\nCategoría no válida\n");
                }

            } else if (opcion == 2) {

                mostrarInstrucciones();

            } else if (opcion == 3) {

                System.out.println("\n---------------------------------");
                System.out.println("Gracias por jugar ");
                System.out.println("PUNTAJE TOTAL ACUMULADO: " + puntajeGlobal + " puntos.");
                System.out.println("---------------------------------");

            } else {

                System.out.println("Opción no válida\n");
            }
        }

        teclado.close();
    }

    public static String[][] preguntasHistoria() {
        return new String[][] {
            {"1. ¿En qué año llegó Cristóbal Colón a América?", "A) 1490 B) 1492 C) 1500 D) 1485"},
            {"2. ¿Cuál fue la civilización que construyó las pirámides de Giza?", "A) Romanos B) Griegos C) Egipcios D) Mayas"},
            {"3. ¿Quién fue el primer emperador de Roma?", "A) Julio César B) Nerón C) Augusto D) Trajano"},
            {"4. ¿En qué año comenzó la Segunda Guerra Mundial?", "A) 1938 B) 1939 C) 1941 D) 1945"},
            {"5. ¿Qué imperio dominó gran parte de Sudamérica antes de los españoles?", "A) Azteca B) Maya C) Inca D) Olmeca"},
            {"6. ¿Quién descubrió América?", "A) Magallanes B) Colón C) Cortés D) Pizarro"},
            {"7. ¿Dónde se originó la democracia?", "A) Roma B) Egipto C) Atenas D) China"},
            {"8. ¿Quién fue Napoleón Bonaparte?", "A) Rey de Inglaterra B) Emperador francés C) Filósofo D) Científico"},
            {"9. ¿En qué continente ocurrió la Revolución Industrial?", "A) América B) Asia C) Europa D) África"},
            {"10. ¿Qué muro cayó en 1989?", "A) Muro de China B) Muro de Berlín C) Muro de Roma D) Muro de París"}
        };
    }
    public static String[][] preguntasCiencia() {
        return new String[][] {
            {"1. ¿Cuál es el planeta más cercano al Sol?", "A) Venus B) Tierra C) Mercurio D) Marte"},
            {"2. ¿Qué gas respiramos principalmente?", "A) Oxígeno B) Nitrógeno C) Hidrógeno D) CO2"},
            {"3. ¿Quién formuló la teoría de la relatividad?", "A) Newton B) Einstein C) Galileo D) Tesla"},
            {"4. ¿Qué parte de la célula contiene el ADN?", "A) Núcleo B) Membrana C) Citoplasma D) Ribosoma"},
            {"5. ¿Cuál es el estado del agua a 0°C?", "A) Gas B) Líquido C) Sólido D) Plasma"},
            {"6. ¿Qué órgano bombea la sangre?", "A) Pulmón B) Cerebro C) Corazón D) Hígado"},
            {"7. ¿Cuál es el hueso más largo del cuerpo?", "A) Tibia B) Fémur C) Húmero D) Cráneo"},
            {"8. ¿Qué fenómeno explica los colores?", "A) Gravedad B) Luz y espectro C) Magnetismo D) Electricidad"},
            {"9. ¿Cuántos planetas hay en el sistema solar?", "A) 7 B) 8 C) 9 D) 10"},
            {"10. ¿Qué instrumento mide los terremotos?", "A) Termómetro B) Barómetro C) Sismógrafo D) Telescopio"}
        };
    }

    public static String[][] preguntasMatematicas() {
        return new String[][] {
            {"1. Si 2x + 5 = 15, x =", "A) 5 B) 10 C) 15 D) 20"},
            {"2. Si x² = 49, soluciones =", "A) 7 B) -7 C) ±7 D) 14"},
            {"3. Pendiente de y = 3x + 2", "A) 2 B) 3 C) 5 D) 1"},
            {"4. Si 3x - 4 = 11, x =", "A) 3 B) 4 C) 5 D) 6"},
            {"5. Área de triángulo", "A) base×altura B) (base×altura)/2 C) base+altura D) base²"},
            {"6. Pitágoras (3 y 4)", "A) 5 B) 6 C) 7 D) 4"},
            {"7. f(x)=2x+3, f(4) =", "A) 8 B) 10 C) 11 D) 12"},
            {"8. x/2 + 3 = 7", "A) 6 B) 7 C) 8 D) 10"},
            {"9. Área rectángulo (10x5)", "A) 50 B) 30 C) 20 D) 60"},
            {"10. Derivada de x²", "A) x B) 2x C) x² D) 2"}
        };
    }

    public static String[][] preguntasEntretenimiento() {
        return new String[][] {
            {"1. ¿Cuál es la película más taquillera de la historia?", "A) Avatar B) Titanic C) Avengers: Endgame D) Star Wars VII"},
            {"2. ¿Cómo se llama el fontanero más famoso de los videojuegos creado por Nintendo?", "A) Sonic B) Link C) Donkey Kong D) Mario"}
        };
    }

    public static int jugar(Scanner teclado, String[][] p, String[] c, int indicePregunta, int puntosTotales) {
        if (indicePregunta >= p.length) {
            return puntosTotales;
        }

        System.out.println(p[indicePregunta][0]);
        System.out.println(p[indicePregunta][1]);

        int puntosPregunta = recursividad(teclado, c[indicePregunta], 1);
        
        return jugar(teclado, p, c, indicePregunta + 1, puntosTotales + puntosPregunta);
    }

    public static int recursividad(Scanner teclado, String correcta, int intento) {
        System.out.print("Tu respuesta: ");
        String r = teclado.nextLine().toUpperCase();

        if (r.equals(correcta)) {
            System.out.println("Correcto\n");
            if (intento == 1) return 100;
            if (intento == 2) return 50;
            if (intento == 3) return 25;
            return 0;
        } else {
            System.out.println("Incorrecto. Inténtalo de nuevo\n");
            return recursividad(teclado, correcta, intento + 1);
        }
    }

    public static void mostrarResultado(int puntos) {
        System.out.println("Puntaje total categoria:  " + puntos + "\n");
    }

    public static void mostrarInstrucciones() {
        System.out.println("\n--- INSTRUCCIONES ---");
        System.out.println("1. Responde cada pregunta con A, B, C o D.");
        System.out.println("2. Menos intentos = más puntos.");
        System.out.println("3. El juego continúa hasta acertar.");
    }
}