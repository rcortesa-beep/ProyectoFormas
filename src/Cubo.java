public class Cubo extends Cuerpo {
    private Cuadrado cara;

    public Cubo(Cuadrado cara) {
        this.cara = cara;
    }

    public double calcularPerimetro() {
        return cara.calcularPerimetro() * 3;
    }

    public double calcularArea() {
        return 6 * cara.calcularArea();
    }

    public double calcularVolumen() {
        return Math.pow(cara.getLado(), 3);
    }

    public void imprimirInformacion() {
        System.out.print("Cubo (compuesto por " + cara.toString() + ") -> ");
        super.imprimirInformacion();
    }
}