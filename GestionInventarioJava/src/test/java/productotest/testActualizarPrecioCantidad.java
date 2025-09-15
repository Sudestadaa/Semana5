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


public class testActualizarPrecioCantidad {
    
    @Test
    public void testActualizarPrecioCantidad() {
        Producto p = new Producto("P002", "Cuaderno", "Cuaderno TORRE", 200.0, 50);     // Crea un objeto Producto con datos iniciales
        p.actualizarPrecio(220.0);                                                      // Actualiza el precio usando el método correspondiente
        assertEquals(220.0, p.getPrecio(), 0.0);                                        // Verifica que el nuevo precio quedó asignado correctamente 

        p.setCantidadEnStock(30);                                                       // Cambia la cantidad en stock usando el setter
        assertEquals(30, p.getCantidadEnStock());                                       // Verifica que la cantidad en stock fue actualizada correctamente
    }
    
}
