package tareasprogramacionsistemas;

public class SimilitudSimple {

    // Producto punto entre dos vectores
    public static double productoPunto(int[] v1, int[] v2) {
        double suma = 0;
        for (int i = 0; i < v1.length; i++) {
            suma += v1[i] * v2[i];
        }
        return suma;
    }

    // Norma de un vector
    public static double norma(int[] v) {
        double suma = 0;
        for (int i = 0; i < v.length; i++) {
            suma += v[i] * v[i];
        }
        return Math.sqrt(suma);
    }

    // Similitud del coseno
    public static double similitudCoseno(int[] v1, int[] v2) {
        return productoPunto(v1, v2) / (norma(v1) * norma(v2));
    }

    public static void main(String[] args) {

        // Documentos convertidos en vectores directamente
        int[] doc1 = {1, 1, 1, 1, 0};
        int[] doc2 = {1, 0, 1, 1, 1};

        double similitud = similitudCoseno(doc1, doc2);

        System.out.println("Similitud entre documentos: " + similitud);
    }
}
