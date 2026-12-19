package proyeccct;

import java.util.ArrayList;
import java.util.Scanner;

public class burbuja_sort {

    public static void main(String[] args) {
        ArrayList<String> Games = new ArrayList<>();
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;

        // Datos iniciales
        Games.add("gta");
        Games.add("mario");
        Games.add("sonic");
        Games.add("the walking dead");
        Games.add("fallout");

        while (opcion != 7) {
            System.out.println("\n--- MENU CRUD ---");
            System.out.println("1. Crear");
            System.out.println("2. Leer");
            System.out.println("3. Actualizar");
            System.out.println("4. Eliminar");
            System.out.println("5. Ordenar (Burbuja)");
            System.out.println("6. Ordenar (shell)");
            System.out.println("7. Salir");
            System.out.print("Opcion: ");

            if (teclado.hasNextInt()) {
                opcion = teclado.nextInt();
                teclado.nextLine(); // Limpiar el buffer
            } else {
                System.out.println("Por favor ingresa un número válido.");
                teclado.nextLine();
                continue;
            }

            switch (opcion) {
                case 1:
                    anadir(Games, teclado);
                    break;
                case 2:
                    leer(Games);
                    break;
                case 3:
                    actualizar(Games, teclado);
                    break;
                case 4:
                    eliminar(Games, teclado);
                    break;
                case 5:
                    ordenar(Games);
                    break;
                case 6:
                shell(Games);
                break;
                case 7:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }
        }
        teclado.close();
    }

   

    public static void anadir(ArrayList<String> lista, Scanner teclado) {
        System.out.print("Nombre del juego: ");
        String nuevoJuego = teclado.nextLine();
        lista.add(nuevoJuego);
        System.out.println("Guardado correctamente.");
    }

    public static void leer(ArrayList<String> lista) {
        System.out.println("\n--- LISTA DE JUEGOS ---");
        if (lista.isEmpty()) {
            System.out.println("La lista está vacía.");
        } else {
            for (int i = 0; i < lista.size(); i++) {
                System.out.println(i + ". " + lista.get(i));
            }
        }
    }

    public static void actualizar(ArrayList<String> lista, Scanner teclado) {
        System.out.print("Ingrese el índice a actualizar: ");
        int idx = teclado.nextInt();
        teclado.nextLine();
        if (idx >= 0 && idx < lista.size()) {
            System.out.print("Nuevo nombre: ");
            String nuevoNombre = teclado.nextLine();
            lista.set(idx, nuevoNombre);
            System.out.println("Actualizado correctamente.");
        } else {
            System.out.println("Índice fuera de rango.");
        }
    }

    public static void eliminar(ArrayList<String> lista, Scanner teclado) {
        System.out.print("Ingrese el índice a eliminar: ");
        int idx = teclado.nextInt();
        teclado.nextLine();
        if (idx >= 0 && idx < lista.size()) {
            lista.remove(idx);
            System.out.println("Eliminado correctamente.");
        } else {
            System.out.println("Índice fuera de rango.");
        }
    }

    public static void ordenar(ArrayList<String> lista) {
        int n = lista.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (lista.get(j).compareToIgnoreCase(lista.get(j + 1)) > 0) {
                    String temp = lista.get(j);
                    lista.set(j, lista.get(j + 1));
                    lista.set(j + 1, temp);
                }
            }
        }
        System.out.println("Lista ordenada alfabéticamente con éxito.");
    }
    public static void shell(ArrayList<String> lista) {
        int n = lista.size();
        for (int salto = n / 2; salto > 0; salto /= 2) {
            for (int i = salto; i < n; i++) {
                String aux = lista.get(i);
                int j = i;
                while (j >= salto && lista.get(j - salto).compareTo(aux) > 0) {
                    lista.set(j, lista.get(j - salto));
                    j -= salto;
                }
                lista.set(j, aux);
            }
        }
   
    }
   
    }