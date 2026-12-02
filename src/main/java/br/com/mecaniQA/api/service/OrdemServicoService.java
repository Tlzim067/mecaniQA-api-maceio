package br.com.mecaniQA.api.service;

import br.com.mecaniQA.api.dto.OrdemServicoRequestDTO;
import br.com.mecaniQA.api.dto.OrdemServicoResponseDTO;
import br.com.mecaniQA.api.dto.ServicoResponseDTO;
import br.com.mecaniQA.api.exception.RecursoNaoEncontradoException;
import br.com.mecaniQA.api.exception.RegraNegocioException;
import br.com.mecaniQA.api.mapper.OrdemServicoMapper;
import br.com.mecaniQA.api.mapper.ServicoMapper;
import br.com.mecaniQA.api.model.OrdemServico;
import br.com.mecaniQA.api.model.Servico;
import br.com.mecaniQA.api.model.StatusOrdemServico;
import br.com.mecaniQA.api.repository.OrdemServicoRepository;
import br.com.mecaniQA.api.repository.ServicoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class OrdemServicoService {

    private final OrdemServicoRepository repository;
    private final OrdemServicoMapper mapper;
    private final ServicoRepository servicoRepository;
    private final ServicoMapper servicoMapper;

    public OrdemServicoService(OrdemServicoRepository repository, OrdemServicoMapper mapper,
                               ServicoRepository servicoRepository, ServicoMapper servicoMapper) {
        this.repository = repository;
        this.mapper = mapper;
        this.servicoRepository = servicoRepository;
        this.servicoMapper = servicoMapper;
    }

    @Transactional
    public OrdemServicoResponseDTO criar(OrdemServicoRequestDTO dto) {
        if (dto == null || vazio(dto.getDescricao()) || vazio(dto.getCliente()) || vazio(dto.getVeiculo())) {
            throw new RegraNegocioException("Descrição, cliente e veículo são obrigatórios.");
        }
        OrdemServico salva = repository.save(mapper.toEntity(dto));
        return mapper.toDTO(salva);
    }

    @Transactional
    public OrdemServicoResponseDTO atualizarStatus(Long id, StatusOrdemServico novoStatus) {
        OrdemServico os = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Ordem de Serviço " + id + " não encontrada."));
        os.setStatus(novoStatus);
        return mapper.toDTO(repository.save(os));
    }

    @Transactional
    public List<ServicoResponseDTO> adicionarServico(Long osId, Long servicoId) {
        OrdemServico os = repository.findById(osId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Ordem de Serviço " + osId + " não encontrada."));
        Servico servico = servicoRepository.findById(servicoId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Serviço com ID " + servicoId + " não encontrado."));
        os.getServicos().add(servico);
        repository.save(os);
        return os.getServicos().stream().map(servicoMapper::toDTO).toList();
    }

    @Transactional(readOnly = true)
    public OrdemServicoResponseDTO buscarPorId(Long id) {
        return repository.findById(id)
                .map(mapper::toDTO)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Ordem de Serviço " + id + " não encontrada."));
    }

    @Transactional(readOnly = true)
    public List<OrdemServicoResponseDTO> listar() {
        return repository.findAll().stream().map(mapper::toDTO).toList();
    }

    private boolean vazio(String s) {
        return s == null || s.isBlank();
    }
}