package Tema4_OptimizaciónYDocumentación.Integradora.SegundaParte;

import javax.swing.*;

/**
 * Clase que representa un cubo con sus getter y setters, además de sus métodos para calcular el área y el volumen.
 */
public class Cubo {
    private float lado;
    private float areaBase;
    private float volumen;

    /**
     * Constructor vacío del cubo.
     */
    public Cubo() {

    }

    /**
     * Constructor del cubo que recibe el lado, el área de la base y el volumen como parámetros.
     * @param lado
     */
    //Acabo de añadir que en el construtor se realicen los cálculos del área de la base y el volumen a partir del lado recibido como parámetro.
    public Cubo(float lado) {
        this.lado = lado;
    }

    /**
     * A partir del lado recibido como parámetro realiza el cálculo del área de la base (lado * lado).
     * @return El área de la base del cubo.
     */
    public float calcularAreaBase() {
        this.areaBase = lado * lado;
        return this.areaBase;
    }

    /**
     * A partir del lado recibido como parámetro realiza el cálculo del volumen (lado * lado * lado).
     * @return El volumen del cubo.
     */
    public float calcularVolumen() {
        this.volumen = lado * lado * lado;
        return this.volumen;
    }

    /**
     * Solicita al usuario que ingrese el lado del cubo. Idea para cubo inicializados con el constructor vacío. En caso de que el cubo tenga un lado asignado, el método será para sustituir el lado anterior por el nuevo ingresado por el usuario.
     */
    public void solicitarLadoUsuario(String mensaje) {
        try {
            String lado = JOptionPane.showInputDialog(null, mensaje);
            this.lado = Float.parseFloat(lado); // Asigna el valor ingresado al atributo lado del cubo.
        } catch (NumberFormatException e) {
            System.out.println("Error: El valor ingresado no es un número válido.");
        }
    }

    /**
     * Imprime el área de la base del cubo y el volumen del cubo utilizando el método calcularAreaBase.
     */
    public void imprimirAreaCubo() {
        float area = calcularAreaBase();
        JOptionPane.showMessageDialog(null, "El área de la base del cubo es: " + area);
    }

    /**
     * Imprime el volúmen del cubo mediante el método calcularVolumen.
     */
    public void imprimirVolumenCubo() {
        float area = calcularVolumen();
        JOptionPane.showMessageDialog(null, "El volumen del cubo es: " + area);
    }

    /**
     * Getter del lado del cubo.
     * @return El lado del cubo.
     */
    public float getLado() {
        return lado;
    }

    /**
     * Setter del lado del cubo.
     * @param lado
     */
    public void setLado(float lado) {
        this.lado = lado;
    }

    /**
     * Getter del área de la base del cubo.
     * @return El área de la base del cubo.
     */
    public float getAreaBase() {
        return areaBase;
    }

    /**
     * Setter del área de la base del cubo.
     * @param areaBase
     */
    public void setAreaBase(float areaBase) {
        this.areaBase = areaBase;
    }

    /**
     * Getter del volumen del cubo.
     * @return El volumen del cubo.
     */
    public float getVolumen() {
        return volumen;
    }

    /**
     * Setter del volumen del cubo.
     * @param volumen
     */
    public void setVolumen(float volumen) {
        this.volumen = volumen;
    }

    /**
     * Genera el estado del cubo con su lado, área de la base y volumen.
     * @return String que representa el cubo.
     */
    @Override
    public String toString() {
        return "Cubo{" +
                "lado=" + lado +
                ", areaBase=" + areaBase +
                ", volumen=" + volumen +
                '}';
    }
}
