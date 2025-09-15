/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inventariotest;

import modelo.Inventario;
import modelo.Producto;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import org.junit.Before;
import org.junit.Test;

/**
 *
 * @author Luis
 */
public class testEliminarProducto {
    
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
    public void testEliminarProducto() {
        inventario.agregarProducto(p1);
        inventario.agregarProducto(p2);
        assertTrue(inventario.eliminarProducto("P001"));                                    // Eliminar producto existente
        assertFalse(inventario.listarProductos().contains(p1));                             // Confirma que fue eliminado

        assertFalse(inventario.eliminarProducto("P999"));                                   // Intenta eliminar un ID que no existe
    }
    
}
