public class Tetraedro extends Cuerpo {
    private Equilatero base;

    public Tetraedro(Equilatero base) {
        this.base = base;
    }

    public double calcularPerimetro() {
        return base.calcularPerimetro() * 2;
    }

    public double calcularArea() {
        return 4 * base.calcularArea();
    }

    public double calcularVolumen() {
        return Math.pow(base.getLado1(), 3) / (6 * Math.sqrt(2));
    }

    public void imprimirInformacion() {
        System.out.print("Tetraedro (Base: " + base.toString() + ") -> ");
        super.imprimirInformacion();
    }
}