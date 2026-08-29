package com.base.ku.controller;

import com.base.ku.model.Empleado;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/empleados")
public class EmpleadoController {

    private List<Empleado> empleados = new ArrayList<>();

    public EmpleadoController() {
        empleados.add(new Empleado(1, "Carlos", "Programador", 7000, "IT"));
        empleados.add(new Empleado(2, "Ana", "Contadora", 6000, "Finanzas"));
        empleados.add(new Empleado(3, "Luis", "Supervisor", 6500, "Operaciones"));
        empleados.add(new Empleado(4, "Maria", "Analista", 5500, "IT"));
        empleados.add(new Empleado(5, "Jose", "Gerente", 10000, "Administracion"));
    }

    @GetMapping
    public List<Empleado> obtenerTodos() {
        return empleados;
    }

    @GetMapping("/{id}")
    public Empleado obtenerPorId(@PathVariable int id) {
        for (Empleado empleado : empleados)
            if (empleado.getId() == id)
                return empleado;

        return null;
    }

    @PostMapping
    public Empleado agregar(@RequestBody Empleado empleado) {
        empleados.add(empleado);
        return empleado;
    }

    @PutMapping("/{id}")
    public Empleado actualizar(@PathVariable int id, @RequestBody Empleado nuevo) {
        for (Empleado empleado : empleados) {
            if (empleado.getId() == id) {
                empleado.setNombre(nuevo.getNombre());
                empleado.setPuesto(nuevo.getPuesto());
                empleado.setSalario(nuevo.getSalario());
                empleado.setDepartamento(nuevo.getDepartamento());
                return empleado;
            }
        }
        return null;
    }

    @PatchMapping("/{id}")
    public Empleado actualizarParcial(@PathVariable int id, @RequestBody Map<String, Object> cambios) {
        for (Empleado empleado : empleados) {
            if (empleado.getId() == id) {

                if (cambios.containsKey("nombre"))
                    empleado.setNombre((String) cambios.get("nombre"));

                if (cambios.containsKey("puesto"))
                    empleado.setPuesto((String) cambios.get("puesto"));

                if (cambios.containsKey("salario"))
                    empleado.setSalario(((Number) cambios.get("salario")).doubleValue());

                if (cambios.containsKey("departamento"))
                    empleado.setDepartamento((String) cambios.get("departamento"));

                return empleado;
            }
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable int id) {
        return empleados.removeIf(e -> e.getId() == id)
                ? "Empleado eliminado"
                : "Empleado no encontrado";
    }
}