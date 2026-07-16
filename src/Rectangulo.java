public class Rectangulo extends Figura {
    private double base;
    private double altura;

    public Rectangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    public double getBase() { return base; }
    public void setBase(double base) { this.base = base; }
    public double getAltura() { return altura; }
    public void setAltura(double altura) { this.altura = altura; }

    public double calcularPerimetro() {
        return 2 * (base + altura);
    }

    public double calcularArea() {
        return base * altura;
    }

    public static Rectangulo crearRectangulo(double base, double altura) {
        if (base == altura) {
            return new Cuadrado(base);
        } else {
            return new Rectangulo(base, altura);
        }
    }

    public void imprimirInformacion() {
        System.out.println("Rectangulo -> Base: " + base + ", Altura: " + altura + " | Area: " + calcularArea() + " | Perimetro: " + calcularPerimetro());
    }

    public String toString() {
        return "Rectangulo [Base: " + base + ", Altura: " + altura + "]";
    }

    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Rectangulo)) return false;
        Rectangulo o = (Rectangulo) obj;
        return Double.compare(o.base, base) == 0 && Double.compare(o.altura, altura) == 0;
    }
}