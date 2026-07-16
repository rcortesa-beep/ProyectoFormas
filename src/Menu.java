import java.util.Scanner;

public class Menu {
    private Coleccion coleccion;
    private Scanner scanner;

    public Menu() {
        coleccion = new Coleccion();
        scanner = new Scanner(System.in);
    }

    public void desplegar() {
        int opcion = 0;
        do {
            System.out.println("\nMENU GEOMETRICO");
            System.out.println("1. Agregar Figura Plana");
            System.out.println("2. Agregar Cuerpo Solido");
            System.out.println("3. Listar Figuras Planas");
            System.out.println("4. Listar Cuerpos Solidos");
            System.out.println("5. Mostrar Totales (Area, Perimetro, Volumen)");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1: menuFiguras(); break;
                case 2: menuCuerpos(); break;
                case 3: listarFiguras(); break;
                case 4: listarCuerpos(); break;
                case 5: mostrarTotales(); break;
                case 6: System.out.println("Saliendo del sistema..."); break;
                default: System.out.println("Opcion invalida.");
            }
        } while (opcion != 6);
    }

    private void menuFiguras() {
        System.out.println("\nAgregar Figura");
        System.out.println("1. Circulo\n2. Rectangulo o Cuadrado\n3. Rombo\n4. Triangulo");
        int tipo = scanner.nextInt();
        switch (tipo) {
            case 1:
                System.out.print("Radio: ");
                coleccion.agregarFigura(new Circulo(scanner.nextDouble()));
                break;
            case 2:
                System.out.print("Lado 1 (Base): "); double b = scanner.nextDouble();
                System.out.print("Lado 2 (Altura): "); double h = scanner.nextDouble();
                coleccion.agregarFigura(Rectangulo.crearRectangulo(b, h));
                break;
            case 3:
                System.out.print("Diagonal Mayor: "); double dM = scanner.nextDouble();
                System.out.print("Diagonal Menor: "); double dm = scanner.nextDouble();
                System.out.print("Lado: "); double l = scanner.nextDouble();
                coleccion.agregarFigura(new Rombo(dM, dm, l));
                break;
            case 4:
                System.out.print("Lado 1: "); double l1 = scanner.nextDouble();
                System.out.print("Lado 2: "); double l2 = scanner.nextDouble();
                System.out.print("Lado 3: "); double l3 = scanner.nextDouble();
                coleccion.agregarFigura(Triangulo.crearTriangulo(l1, l2, l3));
                break;
        }
    }

    private void menuCuerpos() {
        System.out.println("\nAgregar Cuerpo");
        System.out.println("1. Cubo\n2. Cilindro\n3. Tetraedro\n4. Esfera");
        int tipo = scanner.nextInt();
        switch (tipo) {
            case 1:
                System.out.print("Lado del cubo: ");
                coleccion.agregarCuerpo(new Cubo(new Cuadrado(scanner.nextDouble())));
                break;
            case 2:
                System.out.print("Radio de la base circular: "); double r = scanner.nextDouble();
                System.out.print("Altura del cilindro: "); double h = scanner.nextDouble();
                coleccion.agregarCuerpo(new Cilindro(new Circulo(r), h));
                break;
            case 3:
                System.out.print("Lado del triangulo equilatero base: ");
                coleccion.agregarCuerpo(new Tetraedro(new Equilatero(scanner.nextDouble())));
                break;
            case 4:
                System.out.print("Radio de la esfera: ");
                coleccion.agregarCuerpo(new Esfera(scanner.nextDouble()));
                break;
        }
    }

    private void listarFiguras() {
        System.out.println("\nLista de Figuras Planas");
        for (Figura f : coleccion.getFiguras()) {
            f.imprimirInformacion();
        }
    }

    private void listarCuerpos() {
        System.out.println("\nLista de Cuerpos Solidos");
        for (Cuerpo c : coleccion.getCuerpos()) {
            c.imprimirInformacion();
        }
    }

    private void mostrarTotales() {
        System.out.println("\nTotales de la Coleccion");
        System.out.println("Perimetro Total acumulado: " + coleccion.calcularPerimetroTotal());
        System.out.println("Area Total acumulada: " + coleccion.calcularAreaTotal());
        System.out.println("Volumen Total acumulado: " + coleccion.calcularVolumenTotal());
    }
}