public class Main {
    public static void main(String[] args) {

        // Tabla de verdad AND (Entradas y Salidas esperadas)
        double[][] inputsAND = { {0,0}, {0,1}, {1,0}, {1,1} };
        int[] targetsAND = { 0, 0, 0, 1 };

        // Tabla de verdad OR (Entradas y Salidas esperadas)
        double[][] inputsOR = { {0,0}, {0,1}, {1,0}, {1,1} };
        int[] targetsOR = { 0, 1, 1, 1 };

        // --- PRUEBA 1: Perceptrón Simple (Compuerta AND) ---
        System.out.println("INICIANDO PRUEBA 1: Perceptrón Simple -> AND");
        PerceptronSimple pSimple = new PerceptronSimple(2);
        // Entrenamos por 10 épocas
        pSimple.entrenar(inputsAND, targetsAND, 10);
        pSimple.imprimirResultados(inputsAND, "AND");

        // --- PRUEBA 2: Perceptrón con Tasa de Aprendizaje (Compuerta OR) ---
        System.out.println("INICIANDO PRUEBA 2: Perceptrón con Tasa -> OR");
        // Usamos una tasa de 0.1
        PerceptronConTasa pTasa = new PerceptronConTasa(2, 0.1);
        // Entrenamos por 20 épocas
        pTasa.entrenar(inputsOR, targetsOR, 20);
        pTasa.imprimirResultados(inputsOR, "OR");
    }
}
