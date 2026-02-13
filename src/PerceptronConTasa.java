public class PerceptronConTasa extends PerceptronBase {
    private double tasaAprendizaje;

    public PerceptronConTasa(int nEntradas, double tasaAprendizaje) {
        super(nEntradas);
        this.tasaAprendizaje = tasaAprendizaje;
    }

    @Override
    public void entrenar(double[][] entradas, int[] salidasEsperadas, int epocas) {
        for (int e = 0; e < epocas; e++) {
            for (int i = 0; i < entradas.length; i++) {
                int prediccion = predecir(entradas[i]);
                int error = salidasEsperadas[i] - prediccion;

                if (error != 0) {
                    // Actualización CON TASA: w = w + (tasa * error * entrada)
                    for (int j = 0; j < pesos.length; j++) {
                        pesos[j] += tasaAprendizaje * error * entradas[i][j];
                    }
                    bias += tasaAprendizaje * error;
                }
            }
        }
    }
}