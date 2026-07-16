public abstract class Triangulo extends Figura {
    private double lado1;
    private double lado2;
    private double lado3;

    public Triangulo(double lado1, double lado2, double lado3) {
        this.lado1 = lado1;
        this.lado2 = lado2;
        this.lado3 = lado3;
    }

    public double getLado1() { return lado1; }
    public double getLado2() { return lado2; }
    public double getLado3() { return lado3; }

    public double calcularPerimetro() {
        return lado1 + lado2 + lado3;
    }

    public double calcularArea() {
        double s = calcularPerimetro() / 2;
        return Math.sqrt(s * (s - lado1) * (s - lado2) * (s - lado3));
    }

    public static Triangulo crearTriangulo(double l1, double l2, double l3) {
        if (l1 == l2 && l2 == l3) {
            return new Equilatero(l1);
        } else if (l1 == l2 || l2 == l3 || l1 == l3) {
            return new Isosceles(l1, l2, l3);
        } else {
            return new Escaleno(l1, l2, l3);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Triangulo)) return false;
        Triangulo o = (Triangulo) obj;
        return Double.compare(o.lado1, lado1) == 0 && Double.compare(o.lado2, lado2) == 0 && Double.compare(o.lado3, lado3) == 0;
    }
}
