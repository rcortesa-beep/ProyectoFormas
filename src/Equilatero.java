public class Equilatero extends Triangulo {
    public Equilatero(double lado) {
        super(lado, lado, lado);
    }

    public void imprimirInformacion() {
        System.out.println("Triangulo Equilatero -> Lado: " + getLado1() + " | Area: " + calcularArea() + " | Perimetro: " + calcularPerimetro());
    }

    public String toString() {
        return "Equilatero [Lado: " + getLado1() + "]";
    }
}