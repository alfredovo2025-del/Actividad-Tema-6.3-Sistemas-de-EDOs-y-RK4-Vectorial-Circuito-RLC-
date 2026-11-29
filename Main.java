package CircuitoRLC;

public class Main {

    public static void main(String[] args) {

        double t = 0.0;
        double h = 0.2;

        int nPuntos = 25;

        double[] Y = {1.0, 0.0};

        System.out.println("==============================================================================================================");
        System.out.println("RK4 VECTORIAL - CIRCUITO RLC");
        System.out.println("==============================================================================================================");

        System.out.printf(
                "%-4s %-8s %-15s %-15s %-15s %-15s %-15s%n",
                "n",
                "tn",
                "y1(tn)",
                "y2(tn)",
                "qExacta",
                "ErrorExacto",
                "ErrorAbs");

        System.out.println("==============================================================================================================");

        double qExacta =
                SolucionExacta.calcularQExacta(t);

        double errorExacto =
                SolucionExacta.calcularErrorExacto(
                        qExacta,
                        Y[0]);

        double errorAbs =
                SolucionExacta.calcularErrorAbsoluto(
                        qExacta,
                        Y[0]);

        System.out.printf(
                "%-4d %-8.2f %-15.6f %-15.6f %-15.6f %-15.10f %-15.10f%n",
                0,
                t,
                Y[0],
                Y[1],
                qExacta,
                errorExacto,
                errorAbs);

        for (int i = 1; i <= nPuntos; i++) {

            Y = MetodoRK4.pasoRK4(t, h, Y);

            t += h;

            qExacta =
                    SolucionExacta.calcularQExacta(t);

            errorExacto =
                    SolucionExacta.calcularErrorExacto(
                            qExacta,
                            Y[0]);

            errorAbs =
                    SolucionExacta.calcularErrorAbsoluto(
                            qExacta,
                            Y[0]);

            System.out.printf(
                    "%-4d %-8.2f %-15.6f %-15.6f %-15.6f %-15.10f %-15.10f%n",
                    i,
                    t,
                    Y[0],
                    Y[1],
                    qExacta,
                    errorExacto,
                    errorAbs);
        }
    }
}