package br.com.mecaniQA.api.mapper;

import br.com.mecaniQA.api.dto.ItemPedidoResponseDTO;
import br.com.mecaniQA.api.dto.PedidoPecasResponseDTO;
import br.com.mecaniQA.api.model.PedidoPecas;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PedidoPecasMapper {

    public PedidoPecasResponseDTO toDTO(PedidoPecas pedido) {
        List<ItemPedidoResponseDTO> itens = pedido.getItens().stream()
                .map(i -> new ItemPedidoResponseDTO(i.getId(), i.getPeca().getId(),
                        i.getQuantidade(), i.getPrecoUnitario()))
                .toList();
        double total = itens.stream().mapToDouble(i -> i.quantidade() * i.precoUnitario()).sum();
        return new PedidoPecasResponseDTO(pedido.getId(), pedido.getObservacao(),
                pedido.getStatus(), itens, total);
    }
}