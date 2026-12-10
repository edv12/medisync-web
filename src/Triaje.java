public class Triaje {

    public static final int PRESION_MIN = 50;
    public static final int PRESION_MAX = 250;

    // Version 2: valida que la lectura este entre 50 y 250 mmHg
    public static boolean esLecturaValida(int lectura) {
        return lectura >= PRESION_MIN && lectura <= PRESION_MAX;
    }

    public static double promedio(int a, int b, int c) {
        return (a + b + c) / 3.0;
    }
}
