package br.com.mecaniQA.api.dto;

import br.com.mecaniQA.api.model.StatusPedidoPecas;
import java.util.List;

public record PedidoPecasResponseDTO(Long id, String observacao, StatusPedidoPecas status,
                                     List<ItemPedidoResponseDTO> itens, double total) {
}