package Tema4_OptimizaciónYDocumentación.Integradora.SegundaParte;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        Cubo cubo1 = new Cubo(12);
        cubo1.calcularVolumen(); //Calculo el volumen del cubo 1 para poder compararlo con los otros cubos. Luego uso el getter para obtener su volumen
        Cubo cubo2 = new Cubo(10);
        cubo2.calcularVolumen();
        Cubo cubo3 = new Cubo(); //Voy a crear un cubo con el constructor vacío para solicitar el lado al usuario.
        cubo3.solicitarLadoUsuario("Introduce el lado del cubo 3: ");
        cubo3.calcularVolumen();

        //Para imprimir el cubo con el mayor volumen, tengo que saber cuál es
        Cubo cuboMayor = cubo1; //Supongo que el primer cubo es el mayor y empiezo a hacer comparaciones
        if(cubo2.getVolumen() > cuboMayor.getVolumen()) {
            cuboMayor = cubo2;
        }
        if(cubo3.getVolumen() > cuboMayor.getVolumen()) {
            cuboMayor = cubo3;
        }
        JOptionPane.showMessageDialog(null, "El cubo con mayor volumen es el cubo con lado " + cuboMayor.getLado() + " y volumen " + cuboMayor.getVolumen());
    }
}
