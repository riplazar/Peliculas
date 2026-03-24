package com.example.demo;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;


@RestController
public class PeliculaController {

    private List<Pelicula> peliculas = new ArrayList<>();


    public PeliculaController(){
        // inicializa la lista de peliculas con algunos datos
         peliculas.add(new Pelicula(null, null, 0, null, null, null));
    }

    @getMapping("/peliculas")
    public List<Pelicula> getPeliculas() {
        return peliculas;
    }
}
