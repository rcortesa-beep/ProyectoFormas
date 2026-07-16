import java.util.ArrayList;

public class Coleccion {
    private ArrayList<Figura> figuras;
    private ArrayList<Cuerpo> cuerpos;

    public Coleccion() {
        figuras = new ArrayList<>();
        cuerpos = new ArrayList<>();
    }

    public void agregarFigura(Figura f) {
        figuras.add(f);
    }

    public void agregarCuerpo(Cuerpo c) {
        cuerpos.add(c);
    }

    public ArrayList<Figura> getFiguras() { return figuras; }
    public ArrayList<Cuerpo> getCuerpos() { return cuerpos; }

    public double calcularAreaTotal() {
        double total = 0;
        for (Figura f : figuras) total += f.calcularArea();
        for (Cuerpo c : cuerpos) total += c.calcularArea();
        return total;
    }

    public double calcularPerimetroTotal() {
        double total = 0;
        for (Figura f : figuras) total += f.calcularPerimetro();
        for (Cuerpo c : cuerpos) total += c.calcularPerimetro();
        return total;
    }

    public double calcularVolumenTotal() {
        double total = 0;
        for (Cuerpo c : cuerpos) total += c.calcularVolumen();
        return total;
    }
}