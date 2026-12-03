package com.medisoftbackend.ubicacion.pais;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/paises")
@RequiredArgsConstructor
public class PaisController {

    private final PaisService paisService;

    @GetMapping
    public ResponseEntity<List<Pais>> listadoPaises(){
        List<Pais> paises =  paisService.ListadoDePaises();

        return ResponseEntity.ok(paises);
    }

    @GetMapping("{/buscar}")
    public ResponseEntity<List<Pais>> busquedaPaisPorNombre(@PathVariable String nombrePais){

        return ResponseEntity.ok(paisService.ConsultarPorNombre(nombrePais));
    }
}
