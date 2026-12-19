package paradigmas_de_la_programacion;

public class TrianguloEquilatero extends FiguraGeometrica {
    private double lado;

    public TrianguloEquilatero(double lado) {
        setLado(lado);
    }

    public double getLado() {
        return lado;
    }

    public void setLado(double lado) {
        validarDimension(lado, "lado");
        this.lado = lado;
    }

   
    public double calcularArea() {
        return (Math.sqrt(3) / 4.0) * Math.pow(lado, 2);
    }
}