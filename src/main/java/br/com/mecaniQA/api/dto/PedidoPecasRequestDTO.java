package br.com.mecaniQA.api.dto;

import java.util.ArrayList;
import java.util.List;

public class PedidoPecasRequestDTO {
    private String observacao;
    private List<ItemPedidoRequestDTO> itens = new ArrayList<>();

    public PedidoPecasRequestDTO() {}

    public String getObservacao() { return observacao; }
    public void setObservacao(String observacao) { this.observacao = observacao; }

    public List<ItemPedidoRequestDTO> getItens() { return itens; }
    public void setItens(List<ItemPedidoRequestDTO> itens) { this.itens = itens; }
}