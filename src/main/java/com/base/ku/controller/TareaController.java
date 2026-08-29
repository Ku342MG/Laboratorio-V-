package com.base.ku.controller;

import com.base.ku.model.Tarea;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tareas")
public class TareaController {

    private List<Tarea> tareas = new ArrayList<>();

    public TareaController() {
        tareas.add(new Tarea(1, "Laboratorio", "Completar Spring", "Alta", false));
        tareas.add(new Tarea(2, "Calculo", "Resolver ejercicios", "Alta", false));
        tareas.add(new Tarea(3, "Fisica", "Estudiar examen", "Media", false));
        tareas.add(new Tarea(4, "Git", "Subir repositorio", "Media", true));
        tareas.add(new Tarea(5, "Postman", "Tomar capturas", "Alta", false));
    }

    @GetMapping
    public List<Tarea> obtenerTodos() {
        return tareas;
    }

    @GetMapping("/{id}")
    public Tarea obtenerPorId(@PathVariable int id) {
        for (Tarea tarea : tareas)
            if (tarea.getId() == id)
                return tarea;

        return null;
    }

    @PostMapping
    public Tarea agregar(@RequestBody Tarea tarea) {
        tareas.add(tarea);
        return tarea;
    }

    @PutMapping("/{id}")
    public Tarea actualizar(@PathVariable int id, @RequestBody Tarea nuevo) {
        for (Tarea tarea : tareas) {
            if (tarea.getId() == id) {
                tarea.setTitulo(nuevo.getTitulo());
                tarea.setDescripcion(nuevo.getDescripcion());
                tarea.setPrioridad(nuevo.getPrioridad());
                tarea.setCompletada(nuevo.isCompletada());
                return tarea;
            }
        }
        return null;
    }

    @PatchMapping("/{id}")
    public Tarea actualizarParcial(@PathVariable int id, @RequestBody Map<String, Object> cambios) {
        for (Tarea tarea : tareas) {
            if (tarea.getId() == id) {

                if (cambios.containsKey("titulo"))
                    tarea.setTitulo((String) cambios.get("titulo"));

                if (cambios.containsKey("descripcion"))
                    tarea.setDescripcion((String) cambios.get("descripcion"));

                if (cambios.containsKey("prioridad"))
                    tarea.setPrioridad((String) cambios.get("prioridad"));

                if (cambios.containsKey("completada"))
                    tarea.setCompletada((Boolean) cambios.get("completada"));

                return tarea;
            }
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable int id) {
        return tareas.removeIf(t -> t.getId() == id)
                ? "Tarea eliminada"
                : "Tarea no encontrada";
    }
}