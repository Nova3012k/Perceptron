public class Main {
    public static void main(String[] args) {

        // Tabla de verdad AND (Entradas y Salidas esperadas)
        double[][] inputsAND = { {0,0}, {0,1}, {1,0}, {1,1} };
        int[] targetsAND = { 0, 0, 0, 1 };

        // --- PRUEBA 1: Perceptrón Simple (Sin Tasa) -> Compuerta AND ---
        System.out.println("=================================================");
        System.out.println("PRUEBA 1: Perceptrón Simple -> AND");

        PerceptronSimple pSimple = new PerceptronSimple(2);
        pSimple.entrenar(inputsAND, targetsAND, 10);

        pSimple.imprimirResultados(inputsAND, "AND (Versión Simple)");

        // --- PRUEBA 2: Perceptrón con Tasa de Aprendizaje -> Compuerta AND ---
        System.out.println("=================================================");
        System.out.println("PRUEBA 2: Perceptrón con Tasa -> AND");

        PerceptronConTasa pTasa = new PerceptronConTasa(2, 0.1);
        pTasa.entrenar(inputsAND, targetsAND, 20);

        pTasa.imprimirResultados(inputsAND, "AND (Versión con Tasa 0.1)");
    }
}