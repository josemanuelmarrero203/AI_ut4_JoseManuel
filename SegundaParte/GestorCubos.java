package Tema4_OptimizaciónYDocumentación.Integradora.SegundaParte;

import javax.swing.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class GestorCubos {
    private ArrayList<Cubo> cubos;

    public GestorCubos() {
        cubos = new ArrayList<>();
    }

    public void inicializarYPoblarListaCubos() {
        String nCubosString = JOptionPane.showInputDialog("Introduce el número de cubos que quieres crear: ");
        int nCubos = Integer.parseInt(nCubosString);
        for(int i = 1; i <= nCubos; i++) {
            Cubo cubo = new Cubo();
            cubos.add(cubo);
        }
    }

    public void ordenadorCubosMenosAMayorVolumen() {
        Collections.sort(cubos);
        for(Cubo cubo : cubos) {
            System.out.println(cubo.toString());
        }
    }

    public boolean recibeDosCubosCompruebaSiCabeExactamenteDentroDelOtro(Cubo cubo1, Cubo cubo2) {
        if(cubo1.getVolumen() == cubo2.getVolumen()) {
            return true;
        } else {
            return false;
        }
    }
}
