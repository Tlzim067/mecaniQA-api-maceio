package br.com.mecaniQA.api.dto;

public record ItemPedidoResponseDTO(Long id, Long pecaId, int quantidade, double precoUnitario) {
}