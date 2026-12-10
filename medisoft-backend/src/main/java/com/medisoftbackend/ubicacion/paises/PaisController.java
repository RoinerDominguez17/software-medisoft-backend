package com.medisoftbackend.ubicacion.paises;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/paises")
@RequiredArgsConstructor
public class PaisController {

    private final PaisService paisService;

    @GetMapping
    public ResponseEntity<List<PaisResponseDTO>> listadoPaises(){
        return ResponseEntity.ok(paisService.listadoDePaises());
    }
}
