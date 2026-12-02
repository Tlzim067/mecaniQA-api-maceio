package br.com.mecaniQA.api.mapper;

import br.com.mecaniQA.api.dto.OrdemServicoRequestDTO;
import br.com.mecaniQA.api.dto.OrdemServicoResponseDTO;
import br.com.mecaniQA.api.model.OrdemServico;
import br.com.mecaniQA.api.model.StatusOrdemServico;
import org.springframework.stereotype.Component;

@Component
public class OrdemServicoMapper {

    public OrdemServico toEntity(OrdemServicoRequestDTO dto) {
        if (dto == null) {
            return null;
        }
        return OrdemServico.builder()
                .descricao(dto.getDescricao())
                .cliente(dto.getCliente())
                .veiculo(dto.getVeiculo())
                .status(StatusOrdemServico.ABERTA)
                .build();
    }

    public OrdemServicoResponseDTO toDTO(OrdemServico os) {
        if (os == null) {
            return null;
        }
        return new OrdemServicoResponseDTO(
                os.getCodigo(),
                os.getDescricao(),
                os.getCliente(),
                os.getVeiculo(),
                os.getStatus());
    }
}