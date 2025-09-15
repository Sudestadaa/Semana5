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
public class testListarProductos {
    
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
    public void testListarProductos() {
        inventario.agregarProducto(p1);
        inventario.agregarProducto(p2);
        ArrayList<Producto> lista = inventario.listarProductos();                           // Obtiene la lista completa de productos en el inventario
        assertEquals(2, lista.size());                                                      // Verifica que el tamaño de la lista sea 2, debido a que se agregaron dos productos
        assertTrue(lista.contains(p1));                                                     // Verifica que p1 esté dentro de la lista
        assertTrue(lista.contains(p2));                                                     // Verifica que p2 esté dentro de la lista
    }
    
}
