package Tema4_OptimizaciónYDocumentación.Integradora.SegundaParte;

public class Main {
    public static void main(String[] args) {
        GestorCubos gestorCubos = new GestorCubos();
        //Directamente uso el método que se encarga de crear y poblar la lista de cubos
        gestorCubos.inicializarYPoblarListaCubos();
        gestorCubos.ordenadorCubosMenosAMayorVolumen();
    }
}

