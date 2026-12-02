package br.com.mecaniQA.api.mapper;

import br.com.mecaniQA.api.dto.PecaRequestDTO;
import br.com.mecaniQA.api.dto.PecaResponseDTO;
import br.com.mecaniQA.api.model.Peca;
import org.springframework.stereotype.Component;

@Component
public class PecaMapper {

    public Peca toEntity(PecaRequestDTO dto) {
        Peca p = new Peca();
        copiar(dto, p);
        return p;
    }

    public void copiar(PecaRequestDTO dto, Peca p) {
        p.setCodigoBarras(dto.codigoBarras());
        p.setFornecedor(dto.fornecedor());
        p.setQuantidadeEstoque(dto.quantidadeEstoque());
        p.setPrecoCusto(dto.precoCusto());
        p.setPrecoVenda(dto.precoVenda());
        p.setTamanho(dto.tamanho());
        p.setCor(dto.cor());
        p.setCategoria(dto.categoria());
    }

    public PecaResponseDTO toDTO(Peca p) {
        return new PecaResponseDTO(p.getId(), p.getCodigoBarras(), p.getFornecedor(),
                p.getQuantidadeEstoque(), p.getPrecoCusto(), p.getPrecoVenda(),
                p.getDataCadastro(), p.getDataAtualizacao(),
                p.getTamanho(), p.getCor(), p.getCategoria());
    }
}