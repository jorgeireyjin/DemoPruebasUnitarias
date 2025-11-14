package ejemplo.uno;

import java.util.Arrays;
import java.util.Collection;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;
import org.junit.FixMethodOrder;
import org.junit.runner.RunWith;
import org.junit.runners.MethodSorters;
import org.junit.runners.Parameterized;

/**
 *
 * @author jorge
 */
@RunWith(Parameterized.class)
@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class CalculadoraTest {
    
    @Parameterized.Parameter(0)
    public int m1;
    
    @Parameterized.Parameter(1)
    public int m2;
    
    @Parameterized.Parameter(2)    
    public int m3;
    
    
    public CalculadoraTest() {
    }
    
    // CRear el Juego de datos de prueba
    @Parameterized.Parameters(name = "{index}: Test con m1={0}, m2 ={1}, m3 ={2} ")
    public static Collection<Object[]> data() {
        Object[][] data = new Object[][]{{1, 2, 3}, {5, 3, 8}, {6, 5, 11}};
        return Arrays.asList(data);
    }
    
    @BeforeClass
    public static void setUpClass() {
        System.out.println("INiciando los test ...");
    }
    
    @AfterClass
    public static void tearDownClass() {
        System.out.println("Se terminaron todos los test !!");
    }
    
    @Before
    public void setUp() {
       // System.out.println("Iniciando test ...");
    }
    
    @After
    public void tearDown() {
        //System.out.println("FInalizando test ...");        
    }

    /**
     * Test of sumar method, of class Calculadora.
     */
    @Test
    public void testSumar() {
        System.out.println("sumar");
        int a = 6;
        int b = 1;
        Calculadora instance = new Calculadora();
        int expResult = 7;
        //int result = instance.sumar(a, b);
        assertEquals("Resultado:", m3, instance.sumar(m1,m2));
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of restar method, of class Calculadora.
     */
    @Test
    public void testRestar() {
        System.out.println("restar");
        int a = 8;
        int b = 9;
        Calculadora instance = new Calculadora();
        int expResult = -1;
        int result = instance.restar(a, b);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }
    
    @Test
    public void testMultiplicar() {
        System.out.println("multiplicar");
        int a = 8;
        int b = 9;
        Calculadora instance = new Calculadora();
        int expResult = 72;
        int result = instance.multiplicar(a, b);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }
    
}
