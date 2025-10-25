package org.sistemaClimatico.domain.entities;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Clima {
    private String cidade;
    private String pais;
    private String dataHora;
    private float temperatura;
    private float sensacaoTermica;
    private String condicao;
    private int umidade;
    private float ventoKph;
    private float pressaoMb;
}
