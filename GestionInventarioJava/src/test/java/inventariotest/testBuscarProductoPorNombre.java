/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inventariotest;

import java.util.ArrayList;
import modelo.Inventario;
import modelo.Producto;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import org.junit.Before;
import org.junit.Test;

/**
 *
 * @author Luis
 */
public class testBuscarProductoPorNombre {
    
    private Inventario inventario;
    private Producto p1, p2;
    
    // Inicializamos objetos de productos que se ejecutará antes de cada prueba
    @Before
    public void setup() {
        inventario = new Inventario();
        p1 = new Producto("P001", "Lápiz", "Lápiz BIC", 150.0, 100);
        p2 = new Producto("P002", "Cuaderno", "Cuaderno TORRE", 200.0, 50);
    }
    
    @Test
    public void testBuscarProductoPorNombre() {
        inventario.agregarProducto(p1);
        inventario.agregarProducto(p2);

        ArrayList<Producto> encontrados = inventario.buscarProductoPorNombre("Lápiz");      // Busca productos cuyo nombre coincide con "Lápiz"
        assertEquals(1, encontrados.size());                                                // Verifica que solo se haya encontrado un producto
        assertEquals(p1, encontrados.get(0));                                               // Verifica que el producto encontrado sea exactamente el esperados (p1)

        ArrayList<Producto> ninguno = inventario.buscarProductoPorNombre("Calculadora");    // Busca un nombre que no existe en el inventario
        assertTrue(ninguno.isEmpty());                                                      // Verifica que la lista de encontrados esté vacía
    }
    
}
