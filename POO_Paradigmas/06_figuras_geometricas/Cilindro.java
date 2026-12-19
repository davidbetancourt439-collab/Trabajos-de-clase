package paradigmas_de_la_programacion;

public class Cilindro extends FiguraGeometrica {
    private double radio;
    private double altura;

    public Cilindro(double radio, double altura) {
        setRadio(radio);
        setAltura(altura);
    }

    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        validarDimension(radio, "radio");
        this.radio = radio;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        validarDimension(altura, "altura");
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return 2 * Math.PI * radio * (altura + radio);
    }
}