package tareasprogramacionsistemas;
import java.util.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class SimilitudDocumentos {

    // Leer archivo
    public static String leerArchivo(String ruta) throws IOException {
        return new String(Files.readAllBytes(Paths.get(ruta)));
    }

    // Vectorizar documento
    public static int[] vectorizar(List<String> doc, List<String> vocabulario) {
        int[] vector = new int[vocabulario.size()];

        for (int i = 0; i < vocabulario.size(); i++) {
            String palabra = vocabulario.get(i);
            int contador = 0;

            for (String p : doc) {
                if (p.equals(palabra)) {
                    contador++;
                }
            }
            vector[i] = contador;
        }
        return vector;
    }

    // Producto punto
    public static double productoPunto(int[] v1, int[] v2) {
        double suma = 0;
        for (int i = 0; i < v1.length; i++) {
            suma += v1[i] * v2[i];
        }
        return suma;
    }

    // Norma del vector
    public static double norma(int[] v) {
        double suma = 0;
        for (int x : v) {
            suma += x * x;
        }
        return Math.sqrt(suma);
    }

    // Similitud coseno
    public static double similitudCoseno(int[] v1, int[] v2) {
        return productoPunto(v1, v2) / (norma(v1) * norma(v2));
    }

    public static void main(String[] args) throws IOException {

        // Leer documentos desde archivo
        String texto1 = leerArchivo("doc1.txt");
        String texto2 = leerArchivo("doc2.txt");

        List<String> doc1 = Arrays.asList(texto1.split("\\s+"));
        List<String> doc2 = Arrays.asList(texto2.split("\\s+"));

        // Crear vocabulario
        Set<String> vocabSet = new HashSet<>();
        vocabSet.addAll(doc1);
        vocabSet.addAll(doc2);
        List<String> vocabulario = new ArrayList<>(vocabSet);

        int[] v1 = vectorizar(doc1, vocabulario);
        int[] v2 = vectorizar(doc2, vocabulario);

        double similitud = similitudCoseno(v1, v2);

        System.out.println("Similitud entre documentos: " + similitud);
    }
}