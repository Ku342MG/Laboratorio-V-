package com.base.ku.controller;

import com.base.ku.model.Curso;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cursos")
public class CursoController {

    private List<Curso> cursos = new ArrayList<>();

    public CursoController() {
        cursos.add(new Curso(1, "Programacion", "Java", 5, "Presencial"));
        cursos.add(new Curso(2, "Calculo", "Calculo II", 5, "Presencial"));
        cursos.add(new Curso(3, "Fisica", "Fisica II", 4, "Presencial"));
        cursos.add(new Curso(4, "Estadistica", "Estadistica general", 4, "Virtual"));
        cursos.add(new Curso(5, "Microeconomia", "Economia", 3, "Virtual"));
    }

    @GetMapping
    public List<Curso> obtenerTodos() {
        return cursos;
    }

    @GetMapping("/{id}")
    public Curso obtenerPorId(@PathVariable int id) {
        for (Curso curso : cursos)
            if (curso.getId() == id)
                return curso;

        return null;
    }

    @PostMapping
    public Curso agregar(@RequestBody Curso curso) {
        cursos.add(curso);
        return curso;
    }

    @PutMapping("/{id}")
    public Curso actualizar(@PathVariable int id, @RequestBody Curso nuevo) {
        for (Curso curso : cursos) {
            if (curso.getId() == id) {
                curso.setNombre(nuevo.getNombre());
                curso.setDescripcion(nuevo.getDescripcion());
                curso.setCreditos(nuevo.getCreditos());
                curso.setModalidad(nuevo.getModalidad());
                return curso;
            }
        }
        return null;
    }

    @PatchMapping("/{id}")
    public Curso actualizarParcial(@PathVariable int id, @RequestBody Map<String, Object> cambios) {
        for (Curso curso : cursos) {
            if (curso.getId() == id) {

                if (cambios.containsKey("nombre"))
                    curso.setNombre((String) cambios.get("nombre"));

                if (cambios.containsKey("descripcion"))
                    curso.setDescripcion((String) cambios.get("descripcion"));

                if (cambios.containsKey("creditos"))
                    curso.setCreditos(((Number) cambios.get("creditos")).intValue());

                if (cambios.containsKey("modalidad"))
                    curso.setModalidad((String) cambios.get("modalidad"));

                return curso;
            }
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable int id) {
        return cursos.removeIf(c -> c.getId() == id)
                ? "Curso eliminado"
                : "Curso no encontrado";
    }
}