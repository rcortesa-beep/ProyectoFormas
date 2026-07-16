public class Circulo extends Figura {
    private double radio;

    public Circulo(double radio) {
        this.radio = radio;
    }

    public double getRadio() { return radio; }
    public void setRadio(double radio) { this.radio = radio; }

    public double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }

    public double calcularArea() {
        return Math.PI * radio * radio;
    }

    public void imprimirInformacion() {
        System.out.println("Circulo -> Radio: " + radio + " | Area: " + calcularArea() + " | Perimetro: " + calcularPerimetro());
    }

    public String toString() {
        return "Circulo Radio: " + radio;
    }

    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Circulo)) return false;
        Circulo o = (Circulo) obj;
        return Double.compare(o.radio, radio) == 0;
    }
}