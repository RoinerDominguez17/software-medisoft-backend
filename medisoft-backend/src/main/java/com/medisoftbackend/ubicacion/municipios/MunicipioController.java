package com.medisoftbackend.ubicacion.municipios;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/municipios")
@RequiredArgsConstructor
public class MunicipioController {

    private final MunicipioService municipioService;

    @GetMapping("/departamento/{idDepartamento}")
    public ResponseEntity<List<MunicipioResponseDTO>> listarPorDepartamentoId(@PathVariable Long idDepartamento){
        return ResponseEntity.ok(municipioService.consultaPorId(idDepartamento));
    }
}
