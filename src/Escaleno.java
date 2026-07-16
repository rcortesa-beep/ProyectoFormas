public class Escaleno extends Triangulo {
    public Escaleno(double l1, double l2, double l3) {
        super(l1, l2, l3);
    }

    public void imprimirInformacion() {
        System.out.println("Triangulo Escaleno -> Lados: " + getLado1() + ", " + getLado2() + ", " + getLado3() + " | Area: " + calcularArea() + " | Perimetro: " + calcularPerimetro());
    }

    public String toString() {
        return "Escaleno Lados: " + getLado1() + ", " + getLado2() + ", " + getLado3();
    }
}