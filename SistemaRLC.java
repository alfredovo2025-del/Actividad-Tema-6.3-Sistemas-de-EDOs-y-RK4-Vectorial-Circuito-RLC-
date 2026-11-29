package CircuitoRLC;

public class SistemaRLC {

    public static double[] evaluarSistema(double t, double[] Y) {

        double y1 = Y[0];
        double y2 = Y[1];

        double dy1 = y2;
        double dy2 = -y1 - 0.4 * y2;

        return new double[]{dy1, dy2};
    }
}