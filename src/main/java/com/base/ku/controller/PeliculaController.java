package com.base.ku.controller;

import com.base.ku.model.Pelicula;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/peliculas")
public class PeliculaController {

    private List<Pelicula> peliculas = new ArrayList<>();

    public PeliculaController() {
        peliculas.add(new Pelicula(1, "Interstellar", "Christopher Nolan", "Ciencia Ficcion", 2014));
        peliculas.add(new Pelicula(2, "Titanic", "James Cameron", "Drama", 1997));
        peliculas.add(new Pelicula(3, "Avatar", "James Cameron", "Ciencia Ficcion", 2009));
        peliculas.add(new Pelicula(4, "Joker", "Todd Phillips", "Drama", 2019));
        peliculas.add(new Pelicula(5, "Gladiator", "Ridley Scott", "Accion", 2000));
    }

    @GetMapping
    public List<Pelicula> obtenerTodos() {
        return peliculas;
    }

    @GetMapping("/{id}")
    public Pelicula obtenerPorId(@PathVariable int id) {
        for (Pelicula pelicula : peliculas)
            if (pelicula.getId() == id)
                return pelicula;

        return null;
    }

    @PostMapping
    public Pelicula agregar(@RequestBody Pelicula pelicula) {
        peliculas.add(pelicula);
        return pelicula;
    }

    @PutMapping("/{id}")
    public Pelicula actualizar(@PathVariable int id, @RequestBody Pelicula nuevo) {
        for (Pelicula pelicula : peliculas) {
            if (pelicula.getId() == id) {
                pelicula.setTitulo(nuevo.getTitulo());
                pelicula.setDirector(nuevo.getDirector());
                pelicula.setGenero(nuevo.getGenero());
                pelicula.setAnio(nuevo.getAnio());
                return pelicula;
            }
        }
        return null;
    }

    @PatchMapping("/{id}")
    public Pelicula actualizarParcial(@PathVariable int id, @RequestBody Map<String, Object> cambios) {
        for (Pelicula pelicula : peliculas) {
            if (pelicula.getId() == id) {

                if (cambios.containsKey("titulo"))
                    pelicula.setTitulo((String) cambios.get("titulo"));

                if (cambios.containsKey("director"))
                    pelicula.setDirector((String) cambios.get("director"));

                if (cambios.containsKey("genero"))
                    pelicula.setGenero((String) cambios.get("genero"));

                if (cambios.containsKey("anio"))
                    pelicula.setAnio(((Number) cambios.get("anio")).intValue());

                return pelicula;
            }
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable int id) {
        return peliculas.removeIf(p -> p.getId() == id)
                ? "Pelicula eliminada"
                : "Pelicula no encontrada";
    }
}