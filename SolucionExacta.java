package CircuitoRLC;

public class SolucionExacta {

    private static final double WD =
            Math.sqrt(0.96);

    public static double calcularQExacta(double t) {

        return Math.exp(-0.2 * t)
                * (
                Math.cos(WD * t)
                        + (0.2 / WD)
                        * Math.sin(WD * t)
        );
    }

    // Error exacto (con signo)
    public static double calcularErrorExacto(
            double qExacta,
            double yNumerica) {

        return qExacta - yNumerica;
    }

    // Error absoluto
    public static double calcularErrorAbsoluto(
            double qExacta,
            double yNumerica) {

        return Math.abs(qExacta - yNumerica);
    }
}