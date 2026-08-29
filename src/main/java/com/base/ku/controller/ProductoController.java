package com.base.ku.controller;

import com.base.ku.model.Producto;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private List<Producto> productos = new ArrayList<>();

    public ProductoController() {
        productos.add(new Producto(1, "Teclado", 250, "Tecnologia"));
        productos.add(new Producto(2, "Mouse", 125, "Tecnologia"));
        productos.add(new Producto(3, "Monitor", 1500, "Tecnologia"));
        productos.add(new Producto(4, "Silla", 750, "Muebles"));
        productos.add(new Producto(5, "Escritorio", 900, "Muebles"));
    }

    @GetMapping
    public List<Producto> obtenerTodos() {
        return productos;
    }

    @GetMapping("/{id}")
    public Producto obtenerPorId(@PathVariable int id) {
        for (Producto producto : productos) {
            if (producto.getId() == id) {
                return producto;
            }
        }
        return null;
    }

    @PostMapping
    public Producto agregar(@RequestBody Producto producto) {
        productos.add(producto);
        return producto;
    }

    @PutMapping("/{id}")
    public Producto actualizar(@PathVariable int id, @RequestBody Producto nuevo) {
        for (Producto producto : productos) {
            if (producto.getId() == id) {
                producto.setNombre(nuevo.getNombre());
                producto.setPrecio(nuevo.getPrecio());
                producto.setCategoria(nuevo.getCategoria());
                return producto;
            }
        }
        return null;
    }

    @PatchMapping("/{id}")
    public Producto actualizarParcial(@PathVariable int id, @RequestBody Map<String, Object> cambios) {
        for (Producto producto : productos) {
            if (producto.getId() == id) {

                if (cambios.containsKey("nombre"))
                    producto.setNombre((String) cambios.get("nombre"));

                if (cambios.containsKey("precio"))
                    producto.setPrecio(((Number) cambios.get("precio")).doubleValue());

                if (cambios.containsKey("categoria"))
                    producto.setCategoria((String) cambios.get("categoria"));

                return producto;
            }
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable int id) {
        boolean eliminado = productos.removeIf(p -> p.getId() == id);

        if (eliminado)
            return "Producto eliminado";

        return "Producto no encontrado";
    }
}