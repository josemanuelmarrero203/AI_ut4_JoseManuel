package Tema4_OptimizaciónYDocumentación.Integradora.SegundaParte;

import org.junit.Test;
import org.junit.jupiter.api.Assertions;

import static org.junit.jupiter.api.Assertions.*;
import static org.testng.AssertJUnit.assertEquals;

public class CuboTest {
    /**
     * Test para calcular el área de la base de un cubo de lado 5.
     */
    @Test
    public void testCalcularAreaBase() {
        //Creo un cubo con un lado de 5
        Cubo cubo = new Cubo(5);
        //Creo la variable areaBase para almacenar el resultado del método calcularAreaBase
        float areaBase = cubo.calcularAreaBase();
        //El valor esperado del área de la base es 25, ya que 5 * 5 = 25.
        //Con delta permito un margen de error de 0.001 para la comparación de números flotantes.
        assertEquals(25, areaBase, 0.001);
    }

    /**
     * Test para calcular el volumen de un cubo de lado 5.
     */
    @Test
    public void testCalcularVolumen() {
        Cubo cubo = new Cubo(5);
        float volumen = cubo.calcularVolumen();
        assertEquals(125, volumen, 0.001);
    }

    //Añado un tercer test
    @Test
    public void testCalcularVolumen2() {
        Cubo cubo = new Cubo(10);
        float volumen = cubo.calcularVolumen();
        Assertions.assertEquals(1000, volumen, 0.001);
    }
}

