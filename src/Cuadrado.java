public class Cuadrado extends Rectangulo {

    public Cuadrado(double lado) {
        super(lado, lado);
    }

    public double getLado() {
        return getBase();
    }

    public void setLado(double lado) {
        setBase(lado);
        setAltura(lado);
    }

    public void imprimirInformacion() {
        System.out.println("Cuadrado -> Lado: " + getLado() + " | Area: " + calcularArea() + " | Perimetro: " + calcularPerimetro());
    }

    public String toString() {
        return "Cuadrado [Lado: " + getLado() + "]";
    }
}