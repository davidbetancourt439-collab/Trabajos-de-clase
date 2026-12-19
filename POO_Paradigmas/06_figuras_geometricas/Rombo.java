package paradigmas_de_la_programacion;

public class Rombo extends FiguraGeometrica {
    private double diagonalMayor;
    private double diagonalMenor;

    public Rombo(double diagonalMayor, double diagonalMenor) {
        setDiagonalMayor(diagonalMayor);
        setDiagonalMenor(diagonalMenor);
    }

    public double getDiagonalMayor() {
        return diagonalMayor;
    }

    public void setDiagonalMayor(double diagonalMayor) {
        validarDimension(diagonalMayor, "diagonal mayor");
        this.diagonalMayor = diagonalMayor;
    }

    public double getDiagonalMenor() {
        return diagonalMenor;
    }

    public void setDiagonalMenor(double diagonalMenor) {
        validarDimension(diagonalMenor, "diagonal menor");
        this.diagonalMenor = diagonalMenor;
    }

 
    public double calcularArea() {
        return (diagonalMayor * diagonalMenor) / 2.0;
    }
}