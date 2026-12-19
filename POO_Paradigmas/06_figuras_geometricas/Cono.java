package paradigmas_de_la_programacion;

public class Cono extends FiguraGeometrica {
    private double radio;
    private double altura;

    public Cono(double radio, double altura) {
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
        double generatriz = Math.sqrt(Math.pow(radio, 2) + Math.pow(altura, 2));
        return Math.PI * radio * (radio + generatriz);
    }
}