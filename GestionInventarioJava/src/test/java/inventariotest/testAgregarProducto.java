/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inventariotest;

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

public class testAgregarProducto {
    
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
    public void testAgregarProducto() {
        inventario.agregarProducto(p1);                                                     // Agrega un producto válido
        assertTrue(inventario.listarProductos().contains(p1));                              // Verifica que está agregado
        inventario.agregarProducto(null);                                                   // No debe agregar null
        assertEquals(1, inventario.listarProductos().size());                               // Asegura que no se agregó null
    }
    
}
