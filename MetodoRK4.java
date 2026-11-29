package CircuitoRLC;

public class MetodoRK4 {

    public static double[] sumaEscalada(
            double[] A,
            double factor,
            double[] B) {

        double[] resultado = new double[A.length];

        for (int i = 0; i < A.length; i++) {
            resultado[i] = A[i] + factor * B[i];
        }

        return resultado;
    }

    public static double[] pasoRK4(
            double t,
            double h,
            double[] Y) {

        double[] k1 =
                SistemaRLC.evaluarSistema(t, Y);

        double[] k2 =
                SistemaRLC.evaluarSistema(
                        t + h / 2.0,
                        sumaEscalada(Y, h / 2.0, k1));

        double[] k3 =
                SistemaRLC.evaluarSistema(
                        t + h / 2.0,
                        sumaEscalada(Y, h / 2.0, k2));

        double[] k4 =
                SistemaRLC.evaluarSistema(
                        t + h,
                        sumaEscalada(Y, h, k3));

        double[] nuevoY = new double[Y.length];

        for (int i = 0; i < Y.length; i++) {

            nuevoY[i] = Y[i]
                    + (h / 6.0)
                    * (k1[i]
                    + 2.0 * k2[i]
                    + 2.0 * k3[i]
                    + k4[i]);
        }

        return nuevoY;
    }
}