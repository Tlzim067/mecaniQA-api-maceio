// PecaResponseDTO.java
package br.com.mecaniQA.api.dto;

import br.com.mecaniQA.api.model.CategoriaPeca;
import java.time.LocalDateTime;

public record PecaResponseDTO(Long id, String codigoBarras, String fornecedor, int quantidadeEstoque,
                              double precoCusto, double precoVenda, LocalDateTime dataCadastro,
                              LocalDateTime dataAtualizacao, String tamanho, String cor,
                              CategoriaPeca categoria) {
}