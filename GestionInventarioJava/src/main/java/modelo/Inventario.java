/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Luis
 */


import java.util.HashMap;
import java.util.ArrayList;

public class Inventario {
    private HashMap<String, Producto> productos;
    
    public Inventario() {
        productos = new HashMap<>();
    }
    
    // Agregar Producto
    public void agregarProducto(Producto producto) {
        if (producto != null && !productos.containsKey(producto.getCodigo())) {
            productos.put(producto.getCodigo(), producto);
        }
    }
    
    // Eliminar producto por código
    public boolean eliminarProducto(String codigo) {
        return productos.remove(codigo) != null;
    }
    
    // Buscar productos por nombre
    public ArrayList<Producto> buscarProductoPorNombre(String nombre) {
        ArrayList<Producto> resultado = new ArrayList<>();
        for (Producto p : productos.values()) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                resultado.add(p);
            }
        }
        return resultado;
    }
    
    // Listar todos los productos
    public ArrayList<Producto> listarProductos() {
        return new ArrayList<>(productos.values());
    }
    
    // Generar informe 
    public String generarInforme() {
        StringBuilder sb = new StringBuilder("\nInforme de inventario:\n");
        int totalCantidad = 0;
        double valorTotal = 0.0;
        
        for (Producto p : productos.values()) {
            sb.append(p.descripcionDetallada()).append("\n");
            totalCantidad += p.getCantidadEnStock();
            valorTotal += p.getPrecio() * p.getCantidadEnStock();
        }
        sb.append("Total de productos: ").append(productos.size()).append("\n");
        sb.append("Cantidad total en stock: ").append(totalCantidad).append("\n");
        sb.append("Valor total del inventario: $").append(valorTotal).append("\n");
        return sb.toString();
    }
    
}
