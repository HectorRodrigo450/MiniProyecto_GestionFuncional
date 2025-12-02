/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestionproductos;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author hrlm2
 */
public class GestionProductosApp {
    private static List<Producto> inventario = new ArrayList();
    
    public static void inicializarInventario(){
        inventario.add(new Producto("Laptop Gamer", "Tecnologia", 1299.99, 15, true));
        inventario.add(new Producto("Smartphone Samsung", "Electronicos", 699.50, 25, true));
        inventario.add(new Producto("Silla Oficina", "Muebles", 199.99, 8, true));
        inventario.add(new Producto("Cafe Molido", "Alimentos", 12.75, 50, true));
        inventario.add(new Producto("Auriculares Bluetooth", "Audio", 89.99, 0, false));
        inventario.add(new Producto("Libro Programacion", "Libros", 45.50, 12, true));
        inventario.add(new Producto("Televisor 55", "Hogar", 799.00, 5, true));
        inventario.add(new Producto("Zapatos Deportivos", "Calzado", 65.25, 30, true));
        inventario.add(new Producto("Tablet Android", "Tecnologia", 299.99, 3, true));
        inventario.add(new Producto("Camara Digital", "Fotografia", 450.00, 0, false));
    }
    
    public static void ejecutarOperacion(String nombre, Runnable tarea){
        System.out.println("INICIANDO LA TAREA "+nombre);
        tarea.run();
        System.out.println("FINALIZANDO LA TAREA "+nombre);
                
    }
    public static void main(String[] args) {
        
        Runnable mostrarCatalogo = ()->{
            inventario.stream().forEach(l ->System.out.println(l.toString()));
        };
        
        Runnable calcularEstadisticas = ()->{
            double precioPromedio = inventario.stream()
                    .mapToDouble(l -> l.getPrecio())
                    .average()
                    .orElse(0.00);
            int totalStock = inventario.stream()
                    .mapToInt(Producto::getStock)
                    .sum();
            
            Optional<Producto> productoCaro = inventario.stream()
                    .max(Comparator.comparingDouble(l -> l.getPrecio()));
            
            Optional<Producto> productoBarato = inventario.stream()
                    .min(Comparator.comparingDouble(Producto::getPrecio));
            
            if(productoCaro.isPresent()){
                Producto p = productoCaro.get();
                System.out.println("El producto mas caro es "+p.getNombre()+" precio "+p.getPrecio());
            }
            if(productoBarato.isPresent()){
                Producto p = productoBarato.get();
                System.out.println("El producto mas barato es "+p.getNombre()+" precio "+p.getPrecio());
            }
            System.out.println("Precio promedio del inventario: "+precioPromedio);
            System.out.println("Stock total del inventario: "+totalStock);
        };
        
        Runnable aplicarDescuento = ()->{
            inventario.stream()
                    .filter(l -> l.getCategoria().equals("Tecnologia"))
                    .forEach(l -> {
                        l.setPrecio(l.getPrecio()*0.9);
                        });
        };
        
        inicializarInventario();
        ejecutarOperacion("Mostrar Catalogo", mostrarCatalogo);
        ejecutarOperacion("Aplicar Descuento", aplicarDescuento);
        ejecutarOperacion("Mostrar Catalogo", mostrarCatalogo);
        ejecutarOperacion("Calcular Estadistica", calcularEstadisticas);
    }
}
