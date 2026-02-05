package com.primerapi.restapi.controller;

import com.primerapi.restapi.dto.DtoArbolRecurso;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/arboles")
public class ArbolController {

    private List<DtoArbolRecurso> arboles = new ArrayList<>();


    public ArbolController() {
        arboles.add(new DtoArbolRecurso("Roble", 12.5, "SALUDABLE", 80, "Plaza Central"));
        arboles.add(new DtoArbolRecurso("Pino", 20.0, "REGULAR", 60, "Parque Norte"));
        arboles.add(new DtoArbolRecurso("Jacarandá", 8.3, "ENFERMO", 30, "Av. Principal"));
    }

    @GetMapping
    public List<DtoArbolRecurso> obtenerArboles() {
        return arboles;
    }

    @PostMapping
    public DtoArbolRecurso crearArbol(@RequestBody DtoArbolRecurso nuevoArbol){
        arboles.add(nuevoArbol);
        return nuevoArbol;
    }

}
