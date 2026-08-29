package com.base.ku.controller;

import com.base.ku.model.Cliente;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private List<Cliente> clientes = new ArrayList<>();

    public ClienteController() {
        clientes.add(new Cliente(1, "Carlos", "Lopez", "carlos@gmail.com", "55551111"));
        clientes.add(new Cliente(2, "Ana", "Perez", "ana@gmail.com", "55552222"));
        clientes.add(new Cliente(3, "Luis", "Garcia", "luis@gmail.com", "55553333"));
        clientes.add(new Cliente(4, "Maria", "Diaz", "maria@gmail.com", "55554444"));
        clientes.add(new Cliente(5, "Jose", "Ruiz", "jose@gmail.com", "55555555"));
    }

    @GetMapping
    public List<Cliente> obtenerTodos() {
        return clientes;
    }

    @GetMapping("/{id}")
    public Cliente obtenerPorId(@PathVariable int id) {
        for (Cliente cliente : clientes)
            if (cliente.getId() == id)
                return cliente;

        return null;
    }

    @PostMapping
    public Cliente agregar(@RequestBody Cliente cliente) {
        clientes.add(cliente);
        return cliente;
    }

    @PutMapping("/{id}")
    public Cliente actualizar(@PathVariable int id, @RequestBody Cliente nuevo) {
        for (Cliente cliente : clientes) {
            if (cliente.getId() == id) {
                cliente.setNombre(nuevo.getNombre());
                cliente.setApellido(nuevo.getApellido());
                cliente.setCorreo(nuevo.getCorreo());
                cliente.setTelefono(nuevo.getTelefono());
                return cliente;
            }
        }
        return null;
    }

    @PatchMapping("/{id}")
    public Cliente actualizarParcial(@PathVariable int id, @RequestBody Map<String, Object> cambios) {
        for (Cliente cliente : clientes) {
            if (cliente.getId() == id) {

                if (cambios.containsKey("nombre"))
                    cliente.setNombre((String) cambios.get("nombre"));

                if (cambios.containsKey("apellido"))
                    cliente.setApellido((String) cambios.get("apellido"));

                if (cambios.containsKey("correo"))
                    cliente.setCorreo((String) cambios.get("correo"));

                if (cambios.containsKey("telefono"))
                    cliente.setTelefono((String) cambios.get("telefono"));

                return cliente;
            }
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable int id) {
        return clientes.removeIf(c -> c.getId() == id)
                ? "Cliente eliminado"
                : "Cliente no encontrado";
    }
}