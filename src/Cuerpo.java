public abstract class Cuerpo implements Forma {
    public abstract double calcularVolumen();

    public void imprimirInformacion() {
        System.out.println("Area Superficial: " + calcularArea());
        System.out.println("Perimetro Base o Total: " + calcularPerimetro());
        System.out.println("Volumen: " + calcularVolumen());
    }
}