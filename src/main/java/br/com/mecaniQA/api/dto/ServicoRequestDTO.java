// ServicoRequestDTO.java
package br.com.mecaniQA.api.dto;

public record ServicoRequestDTO(String nome, int tempoEstimadoMinutos, double custoTabelado) {
}