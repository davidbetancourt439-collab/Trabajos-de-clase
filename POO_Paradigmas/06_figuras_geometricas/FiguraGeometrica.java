package paradigmas_de_la_programacion;

public abstract class FiguraGeometrica {

   
    protected void validarDimension(double valor, String nombreAtributo) {
        if (valor <= 0) {
            throw new IllegalArgumentException("El valor de " + nombreAtributo + " debe ser mayor a cero.");
        }
    }

   
    public abstract double calcularArea();
    
}