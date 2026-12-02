// PecaRequestDTO.java
package br.com.mecaniQA.api.dto;

import br.com.mecaniQA.api.model.CategoriaPeca;

public record PecaRequestDTO(String codigoBarras, String fornecedor, int quantidadeEstoque,
                             double precoCusto, double precoVenda, String tamanho,
                             String cor, CategoriaPeca categoria) {
}