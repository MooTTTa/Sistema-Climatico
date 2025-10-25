package org.sistemaClimatico.application.usescases;

import lombok.RequiredArgsConstructor;
import org.sistemaClimatico.domain.entities.Clima;
import org.sistemaClimatico.infrastructure.api.WeatherApiClient;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BuscarClimaUseCase {

    private final WeatherApiClient weatherApiClient;

    public Clima execute(String cidade) {
        return weatherApiClient.buscarClimaPorCidade(cidade);
    }
}
