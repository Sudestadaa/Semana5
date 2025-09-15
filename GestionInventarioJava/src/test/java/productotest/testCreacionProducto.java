/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productotest;

import modelo.Producto;
import static org.junit.Assert.assertEquals;
import org.junit.Test;

/**
 *
 * @author Luis
 */

public class testCreacionProducto {
    
    @Test
    public void testCreacionProducto() {
        Producto p = new Producto("P001", "Lápiz", "Lápiz BIC", 150.0, 100);            // Crea una instancia de Producto con datos de prueba
        assertEquals("P001", p.getCodigo());                                            // Verifica que el código asignado es correcto
        assertEquals("Lápiz", p.getNombre());                                           // Verifica que el nombre asignado es correcto
        assertEquals("Lápiz BIC", p.getDescripcion());                                  // Verifica que la descripción asignada es correcta
        assertEquals(150.0, p.getPrecio(), 0.0);                                        // Verifica que el precio asignado es correcto
        assertEquals(100, p.getCantidadEnStock());                                      // Verifica que la cantidad en stock asignada es correcta
    }
    
    
}
