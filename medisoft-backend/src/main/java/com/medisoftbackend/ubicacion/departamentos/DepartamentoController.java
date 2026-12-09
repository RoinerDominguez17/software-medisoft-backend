package com.medisoftbackend.ubicacion.departamentos;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departamentos")
@RequiredArgsConstructor
public class DepartamentoController {

    private final DepartamentoService departamentoService;

    @GetMapping("/pais/{idPais}")
    public ResponseEntity<List<DepartamentoResponseDTO>> listarPorPaisId(@PathVariable Long idPais){
        return ResponseEntity.ok(departamentoService.consultaPorPaisId(idPais));
    }
}