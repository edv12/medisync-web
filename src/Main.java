import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int p1, p2, p3;

        System.out.print("Ingrese lectura 1 de presion sistolica (mmHg): ");
        p1 = sc.nextInt();
        System.out.print("Ingrese lectura 2 de presion sistolica (mmHg): ");
        p2 = sc.nextInt();
        System.out.print("Ingrese lectura 3 de presion sistolica (mmHg): ");
        p3 = sc.nextInt();

        int promedio = Triaje.promedio(p1, p2, p3);
        System.out.println("Presion sistolica promedio: " + promedio + " mmHg");
    }
}
