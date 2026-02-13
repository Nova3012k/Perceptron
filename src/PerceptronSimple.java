public class PerceptronSimple extends PerceptronBase {

    public PerceptronSimple(int nEntradas) {
        super(nEntradas);
    }

    @Override
    public void entrenar(double[][] entradas, int[] salidasEsperadas, int epocas) {
        for (int e = 0; e < epocas; e++) {
            for (int i = 0; i < entradas.length; i++) {
                int prediccion = predecir(entradas[i]);
                int error = salidasEsperadas[i] - prediccion;

                if (error != 0) {
                    // Actualización SIMPLE: w = w + error * entrada
                    for (int j = 0; j < pesos.length; j++) {
                        pesos[j] += error * entradas[i][j];
                    }
                    bias += error;
                }
            }
        }
    }
}