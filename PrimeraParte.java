package Tema4_OptimizaciónYDocumentación.Integradora;

/**
 * Programa que realiza una serie de operaciones matemáticas utilizando un bucle do-while.
 * El programa acumula incrementos y ajusta el resultado basado en condiciones específicas.
 * El programa se ejecuta hasta que el acumulado alcance o supere los 100.
 */
public class PrimeraParte {
    /**
     * Método principal que inicia la ejecución del programa.
     *
     * @param args argumentos de la línea de comandos (no utilizados)
     */
    public static void main(final String[] args) {
        int resultado = 0;
        int baseIncremento = 15;
        int incremento = 20;
        int acumulado = 0;
        do {
            acumulado = getAcumulado(baseIncremento, acumulado);
        } while (acumulado < 100);
    }
    /**
     * Realiza cálculos para actualizar el valor acumulado según el incremento base proporcionado
     * y el valor acumulado actual.
     *
     * @param baseIncremento el valor del incremento base que se añadirá al proceso de acumulación
     * @param acumulado el valor acumulado actual antes de la operación
     * @return el valor acumulado actualizado después de realizar los cálculos
     */
    private static int getAcumulado(int baseIncremento, int acumulado) {
        int incremento;
        int resultado;
        incremento = 10 + baseIncremento;
        acumulado = acumulado + incremento;
        acumulado++;
        if (acumulado < 10) {
            resultado = 15;
            acumulado = acumulado -1;
        } else {
            resultado = 10;
            acumulado = acumulado -1;
        }
        int copiaAcumulado;
        copiaAcumulado = acumulado;
        resultado = copiaAcumulado;
        return acumulado;
    }
}
