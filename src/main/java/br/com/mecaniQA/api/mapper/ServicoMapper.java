package br.com.mecaniQA.api.mapper;

import br.com.mecaniQA.api.dto.ServicoRequestDTO;
import br.com.mecaniQA.api.dto.ServicoResponseDTO;
import br.com.mecaniQA.api.model.Servico;
import org.springframework.stereotype.Component;

@Component
public class ServicoMapper {

    public Servico toEntity(ServicoRequestDTO dto) {
        Servico s = new Servico();
        copiar(dto, s);
        return s;
    }

    public void copiar(ServicoRequestDTO dto, Servico s) {
        s.setNome(dto.nome());
        s.setTempoEstimadoMinutos(dto.tempoEstimadoMinutos());
        s.setCustoTabelado(dto.custoTabelado());
    }

    public ServicoResponseDTO toDTO(Servico s) {
        return new ServicoResponseDTO(s.getId(), s.getNome(), s.getTempoEstimadoMinutos(),
                s.getCustoTabelado(), s.getDataCriacao(), s.getDataAtualizacao());
    }
}