public class Rombo extends Figura {
    private double diagonalMayor;
    private double diagonalMenor;
    private double lado;

    public Rombo(double diagonalMayor, double diagonalMenor, double lado) {
        this.diagonalMayor = diagonalMayor;
        this.diagonalMenor = diagonalMenor;
        this.lado = lado;
    }

    public double getDiagonalMayor() { return diagonalMayor; }
    public void setDiagonalMayor(double dM) { this.diagonalMayor = dM; }
    public double getDiagonalMenor() { return diagonalMenor; }
    public void setDiagonalMenor(double dm) { this.diagonalMenor = dm; }
    public double getLado() { return lado; }
    public void setLado(double lado) { this.lado = lado; }

    public double calcularPerimetro() {
        return 4 * lado;
    }

    public double calcularArea() {
        return (diagonalMayor * diagonalMenor) / 2;
    }

    public void imprimirInformacion() {
        System.out.println("Rombo -> Lado: " + lado + " | Area: " + calcularArea() + " | Perimetro: " + calcularPerimetro());
    }

    public String toString() {
        return "Rombo D: " + diagonalMayor + ", d: " + diagonalMenor + ", Lado: " + lado;
    }

    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Rombo)) return false;
        Rombo o = (Rombo) obj;
        return Double.compare(o.lado, lado) == 0 && Double.compare(o.diagonalMayor, diagonalMayor) == 0;
    }
}