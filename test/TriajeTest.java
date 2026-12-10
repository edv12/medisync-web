public class TriajeTest {

    static void verificar(boolean condicion, String mensaje) {
        if (!condicion) {
            System.err.println("FALLO: " + mensaje);
            System.exit(1);
        }
    }

    public static void main(String[] args) {
        verificar(Triaje.promedio(120, 120, 120) == 120, "promedio(120,120,120) debe ser 120");
        verificar(Math.abs(Triaje.promedio(120, 121, 124) - 121.6667) < 0.001, "promedio(120,121,124) debe ser 121.6667");
        verificar(Triaje.esLecturaValida(120), "120 mmHg debe ser valida");
        verificar(Triaje.esLecturaValida(50) && Triaje.esLecturaValida(250), "los limites 50 y 250 deben ser validos");
        verificar(!Triaje.esLecturaValida(49), "49 mmHg debe ser invalida");
        verificar(!Triaje.esLecturaValida(251), "251 mmHg debe ser invalida");
        System.out.println("Todas las pruebas pasaron.");
    }
}
