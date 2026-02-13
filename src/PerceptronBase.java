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
    protected double calcularSumaPonderada(double[] entradas) {
        double suma = bias;
        for (int i = 0; i < pesos.length; i++) {
            suma += entradas[i] * pesos[i];
        }
        return suma;
    }

    //Metodo de prediccion
    public int predecir(double[] entradas) {
        double z = calcularSumaPonderada(entradas);
        return funcionActivacion(z);
    }

    //metodo abstractp
    public abstract void entrenar(double[][] entradas, int[] salidasEsperadas, int epocas);

    public void imprimirResultados(double[][] entradas, String nombreCompuerta) {
        System.out.println("=================================================");
        System.out.println("RESULTADOS FINALES PARA: " + this.getClass().getSimpleName());
        System.out.println("Objetivo: Aprender compuerta " + nombreCompuerta);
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
            System.out.printf("   1. Suma Ponderada (z) = (%.4f * %.0f) + (%.4f * %.0f) + %.4f = %.4f%n",
                    pesos[0], entrada[0], pesos[1], entrada[1], bias, suma);
            System.out.printf("   2. Activación f(z)    = %s (z >= 0 ? 1 : 0) -> Salida: %d%n",
                    (suma >= 0 ? "TRUE" : "FALSE"), activacion);
            System.out.println("   -------------------");
        }
        System.out.println("\n");
    }
}