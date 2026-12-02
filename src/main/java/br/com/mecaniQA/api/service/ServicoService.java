// ServicoService.java
package br.com.mecaniQA.api.service;

import br.com.mecaniQA.api.dto.ServicoRequestDTO;
import br.com.mecaniQA.api.dto.ServicoResponseDTO;
import br.com.mecaniQA.api.exception.RecursoNaoEncontradoException;
import br.com.mecaniQA.api.exception.RegraNegocioException;
import br.com.mecaniQA.api.mapper.ServicoMapper;
import br.com.mecaniQA.api.model.Servico;
import br.com.mecaniQA.api.repository.ServicoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ServicoService {

    private final ServicoRepository repository;
    private final ServicoMapper mapper;

    public ServicoService(ServicoRepository repository, ServicoMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional
    public ServicoResponseDTO criar(ServicoRequestDTO dto) {
        validar(dto);
        Servico servico = mapper.toEntity(dto);
        LocalDateTime agora = LocalDateTime.now();
        servico.setDataCriacao(agora);
        servico.setDataAtualizacao(agora);
        return mapper.toDTO(repository.save(servico));
    }

    @Transactional(readOnly = true)
    public List<ServicoResponseDTO> listar(String nome) {
        List<Servico> servicos = (nome == null || nome.isBlank())
                ? repository.findAll()
                : repository.buscarPorNome(nome);
        return servicos.stream().map(mapper::toDTO).toList();
    }

    @Transactional(readOnly = true)
    public ServicoResponseDTO buscarPorId(Long id) {
        return mapper.toDTO(obter(id));
    }

    @Transactional
    public ServicoResponseDTO atualizar(Long id, ServicoRequestDTO dto) {
        validar(dto);
        Servico servico = obter(id);
        mapper.copiar(dto, servico);
        servico.setDataAtualizacao(LocalDateTime.now());
        return mapper.toDTO(repository.save(servico));
    }

    @Transactional
    public void excluir(Long id) {
        if (!repository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Serviço com ID " + id + " não encontrado.");
        }
        repository.deleteById(id);
    }

    private Servico obter(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Serviço com ID " + id + " não encontrado."));
    }

    private void validar(ServicoRequestDTO dto) {
        if (dto == null || dto.nome() == null || dto.nome().isBlank()) {
            throw new RegraNegocioException("O nome do serviço é obrigatório.");
        }
        if (dto.tempoEstimadoMinutos() < 0 || dto.custoTabelado() < 0) {
            throw new RegraNegocioException("Tempo e custo não podem ser negativos.");
        }
    }
}