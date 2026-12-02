// ServicoResponseDTO.java
package br.com.mecaniQA.api.dto;

import java.time.LocalDateTime;

public record ServicoResponseDTO(Long id, String nome, int tempoEstimadoMinutos, double custoTabelado,
                                 LocalDateTime dataCriacao, LocalDateTime dataAtualizacao) {
}