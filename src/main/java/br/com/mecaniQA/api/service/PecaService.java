// PecaService.java
package br.com.mecaniQA.api.service;

import br.com.mecaniQA.api.dto.PecaRequestDTO;
import br.com.mecaniQA.api.dto.PecaResponseDTO;
import br.com.mecaniQA.api.exception.RecursoNaoEncontradoException;
import br.com.mecaniQA.api.exception.RegraNegocioException;
import br.com.mecaniQA.api.mapper.PecaMapper;
import br.com.mecaniQA.api.model.CategoriaPeca;
import br.com.mecaniQA.api.model.Peca;
import br.com.mecaniQA.api.repository.PecaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PecaService {

    private final PecaRepository repository;
    private final PecaMapper mapper;

    public PecaService(PecaRepository repository, PecaMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional
    public PecaResponseDTO criar(PecaRequestDTO dto) {
        validar(dto);
        Peca peca = mapper.toEntity(dto);
        LocalDateTime agora = LocalDateTime.now();
        peca.setDataCadastro(agora);
        peca.setDataAtualizacao(agora);
        return mapper.toDTO(repository.save(peca));
    }

    @Transactional(readOnly = true)
    public List<PecaResponseDTO> listar(CategoriaPeca categoria) {
        List<Peca> pecas = categoria == null ? repository.findAll() : repository.findByCategoria(categoria);
        return pecas.stream().map(mapper::toDTO).toList();
    }

    @Transactional(readOnly = true)
    public PecaResponseDTO buscarPorId(Long id) {
        return mapper.toDTO(obter(id));
    }

    @Transactional
    public PecaResponseDTO atualizar(Long id, PecaRequestDTO dto) {
        validar(dto);
        Peca peca = obter(id);
        mapper.copiar(dto, peca);
        peca.setDataAtualizacao(LocalDateTime.now());
        return mapper.toDTO(repository.save(peca));
    }

    @Transactional
    public void excluir(Long id) {
        if (!repository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Peça com ID " + id + " não encontrada.");
        }
        repository.deleteById(id);
    }

    private Peca obter(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Peça com ID " + id + " não encontrada."));
    }

    private void validar(PecaRequestDTO dto) {
        if (dto == null || dto.codigoBarras() == null || dto.codigoBarras().isBlank()) {
            throw new RegraNegocioException("O código de barras é obrigatório.");
        }
        if (dto.quantidadeEstoque() < 0 || dto.precoCusto() < 0 || dto.precoVenda() < 0) {
            throw new RegraNegocioException("Estoque e preços não podem ser negativos.");
        }
    }
}