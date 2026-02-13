public abstract class PerceptronBase {
    protected double[] pesos;
    protected double bias;

    public PerceptronBase(int nEntradas) {
        this.pesos = new double[nEntradas];
        // Inicialización aleatoria pequeña
        for (int i = 0; i < nEntradas; i++) {
            this.pesos[i] = Math.random() * 0.1;
        }
        this.bias = Math.random() * 0.1;
    }

    // Función de Activación (Escalón)
    protected int funcionActivacion(double sumaPonderada) {
        return sumaPonderada >= 0 ? 1 : 0;
    }

    // Cálculo de la Suma Ponderada (z)
    // Fórmula: z = (x1 * w1) + (x2 * w2) + b
    protected double calcularSumaPonderada(double[] entradas) {

        double x1 = entradas[0];
        double w1 = pesos[0];

        double x2 = entradas[1];
        double w2 = pesos[1];

        double z = (x1 * w1) + (x2 * w2) + bias;

        return z;
    }

    public int predecir(double[] entradas) {
        double z = calcularSumaPonderada(entradas);
        return funcionActivacion(z);
    }

    public abstract void entrenar(double[][] entradas, int[] salidasEsperadas, int epocas);

    public void imprimirResultados(double[][] entradas, String nombreCompuerta) {
        System.out.println("=================================================");
        System.out.println("RESULTADOS FINALES PARA: " + this.getClass().getSimpleName());
        System.out.println("-------------------------------------------------");
        System.out.printf("Peso w1 óptimo: %.4f%n", pesos[0]);
        System.out.printf("Peso w2 óptimo: %.4f%n", pesos[1]);
        System.out.printf("Bias b óptimo : %.4f%n", bias);
        System.out.println("-------------------------------------------------");
        System.out.println("VERIFICACIÓN PASO A PASO:");

        for (double[] entrada : entradas) {
            double suma = calcularSumaPonderada(entrada);
            int activacion = funcionActivacion(suma);

            System.out.printf("Patrón [%.0f, %.0f]:%n", entrada[0], entrada[1]);
            // Ajustamos también la impresión para que coincida con la lógica visual
            System.out.printf("   1. Suma (z) = (%.4f * %.0f) + (%.4f * %.0f) + %.4f = %.4f%n",
                    pesos[0], entrada[0], pesos[1], entrada[1], bias, suma);
            System.out.printf("   2. Activación = %s (z >= 0 ? 1 : 0) -> Salida: %d%n",
                    (suma >= 0 ? "TRUE" : "FALSE"), activacion);
            System.out.println("   -------------------");
        }
        System.out.println("\n");
    }
}