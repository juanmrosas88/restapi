package com.primerapi.restapi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PrimerController {

    @GetMapping("/")
    public String testeo(){
        return "Primer Controller listo";
    }
}
