package org.sistemaClimatico.interfaces.controllers;

import lombok.RequiredArgsConstructor;
import org.sistemaClimatico.application.usescases.BuscarClimaUseCase;
import org.sistemaClimatico.domain.entities.Clima;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/clima")
@RequiredArgsConstructor
public class ClimaController {

    private final BuscarClimaUseCase buscarClimaUseCase;

    @GetMapping
    public Clima buscar(@RequestParam String cidade) {
        return buscarClimaUseCase.execute(cidade);
    }
}
