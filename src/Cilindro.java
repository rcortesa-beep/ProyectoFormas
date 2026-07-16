public class Cilindro extends Cuerpo {
    private Circulo base;
    private double altura;

    public Cilindro(Circulo base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    public double calcularPerimetro() {
        return base.calcularPerimetro();
    }

    public double calcularArea() {
        return (2 * base.calcularArea()) + (base.calcularPerimetro() * altura);
    }

    public double calcularVolumen() {
        return base.calcularArea() * altura;
    }

    public void imprimirInformacion() {
        System.out.print("Cilindro (Base: " + base.toString() + ", Altura: " + altura + ") -> ");
        super.imprimirInformacion();
    }
}