package trabajo11;

import java.util.*;

public class trabajo11 {

    public static void main(String[] args) {
        // Conexiones de la red (lista de adyacencia)
        Map<String, List<String>> map = new TreeMap<>();
        map.put("A", List.of("B", "C"));
        map.put("B", List.of("A", "D"));
        map.put("C", List.of("A", "D"));
        map.put("D", List.of("B", "C", "E"));
        map.put("E", List.of("D", "F", "G"));
        map.put("F", List.of("E", "H"));
        map.put("G", List.of("E", "L"));
        map.put("H", List.of("F", "I", "J"));
        map.put("L", List.of("G", "J", "N"));
        map.put("I", List.of("H", "K"));
        map.put("J", List.of("H", "K", "M", "L"));
        map.put("K", List.of("I", "J", "M"));
        map.put("N", List.of("L", "M", "P"));
        map.put("M", List.of("K", "N", "O", "J"));
        map.put("P", List.of("N", "O"));
        map.put("O", List.of("M", "P"));

        // Posición {columna, fila} de cada nodo en la pantalla.
        // Las aristas solo pueden ser horizontales, verticales o diagonales a 45 grados.
        Map<String, int[]> pos = new HashMap<>();
        pos.put("A", new int[]{0, 6});
        pos.put("B", new int[]{4, 2});
        pos.put("C", new int[]{4, 10});
        pos.put("D", new int[]{8, 6});
        pos.put("E", new int[]{16, 6});
        pos.put("F", new int[]{20, 2});
        pos.put("G", new int[]{20, 10});
        pos.put("H", new int[]{30, 2});
        pos.put("I", new int[]{38, 2});
        pos.put("J", new int[]{30, 10});
        pos.put("K", new int[]{38, 10});
        pos.put("L", new int[]{25, 10});
        pos.put("M", new int[]{34, 14});
        pos.put("N", new int[]{29, 14});
        pos.put("O", new int[]{34, 18});
        pos.put("P", new int[]{29, 18});

        // Tamaño del lienzo
        int ancho = 0, alto = 0;
        for (int[] p : pos.values()) {
            ancho = Math.max(ancho, p[0] + 1);
            alto = Math.max(alto, p[1] + 1);
        }
        char[][] lienzo = new char[alto][ancho];
        for (char[] fila : lienzo) Arrays.fill(fila, ' ');

        // Dibujar cada arista una sola vez
        Set<String> dibujadas = new HashSet<>();
        for (Map.Entry<String, List<String>> e : map.entrySet()) {
            String a = e.getKey();
            for (String b : e.getValue()) {
                String clave = a.compareTo(b) < 0 ? a + b : b + a;
                if (!dibujadas.add(clave)) continue;

                int x1 = pos.get(a)[0], y1 = pos.get(a)[1];
                int x2 = pos.get(b)[0], y2 = pos.get(b)[1];
                int dx = x2 - x1, dy = y2 - y1;
                int pasos = Math.max(Math.abs(dx), Math.abs(dy));
                int sx = Integer.signum(dx), sy = Integer.signum(dy);

                char c;
                if (dy == 0) c = '-';
                else if (dx == 0) c = '|';
                else c = (sx * sy > 0) ? '\\' : '/';

                for (int i = 1; i < pasos; i++) {
                    int x = x1 + i * sx, y = y1 + i * sy;
                    if (lienzo[y][x] == ' ' || lienzo[y][x] == c) lienzo[y][x] = c;
                    else lienzo[y][x] = '+'; // cruce de líneas
                }
            }
        }

        // Dibujar los nodos encima de las líneas
        for (Map.Entry<String, int[]> e : pos.entrySet()) {
            lienzo[e.getValue()[1]][e.getValue()[0]] = e.getKey().charAt(0);
        }

        System.out.println("=== MAPA DE LA RED ===\n");
        for (char[] fila : lienzo) {
            System.out.println(new String(fila).replaceAll("\\s+$", ""));
        }
        System.out.println("\nNodos: " + map.size() + " | Aristas: " + dibujadas.size());
    }
}
