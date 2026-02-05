package com.primerapi.restapi.controller;

import com.primerapi.restapi.dto.DtoArbolRecurso;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ArbolController {

    @GetMapping("/arboles")
    public List<DtoArbolRecurso> obtenerArboles() {
        return List.of(
                new DtoArbolRecurso("Roble", 12.5, "SALUDABLE", 80, "Plaza Central"),
                new DtoArbolRecurso("Pino", 20.0, "REGULAR", 60, "Parque Norte"),
                new DtoArbolRecurso("Jacarandá", 8.3, "ENFERMO", 30, "Av. Principal")
        );

    }
}
