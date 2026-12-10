import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int p1 = leerLectura(sc, 1);
        int p2 = leerLectura(sc, 2);
        int p3 = leerLectura(sc, 3);

        double promedio = Triaje.promedio(p1, p2, p3);
        System.out.println("Presion sistolica promedio: " + promedio + " mmHg");
    }

    public static int leerLectura(Scanner sc, int numero) {
        int lectura;
        do {
            System.out.print("Ingrese lectura " + numero + " (" + Triaje.PRESION_MIN
                    + "-" + Triaje.PRESION_MAX + " mmHg): ");
            lectura = sc.nextInt();
        } while (!Triaje.esLecturaValida(lectura));
        return lectura;
    }
}
