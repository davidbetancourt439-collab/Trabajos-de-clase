package paradigmas_de_la_programacion;

public class Circulo extends FiguraGeometrica {
    private double radio;

    public Circulo(double radio) {
        setRadio(radio);
    }

    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        validarDimension(radio, "radio");
        this.radio = radio;
    }


    public double calcularArea() {
        return Math.PI * Math.pow(radio, 2);
    }
}