package com.Web1.demo;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class ProductoService {

    private List<Producto> productos = new ArrayList<>();

    public ProductoService() {

        productos.add(new Producto(1, "Laptop", "Roja", 100));
        productos.add(new Producto(2, "Mouse", "negro", 10));
        productos.add(new Producto(3, "Teclado", "pequeño", 20));
    }

    public List<Producto> obtenerProductos() {
        return productos;
    }

    public Producto obtenerProducto(int id) {
        for (Producto producto : productos) {
            if (producto.getId() == id) {
                return producto;
            }
        }
        return null;
    }

}