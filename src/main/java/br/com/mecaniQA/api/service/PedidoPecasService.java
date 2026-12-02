package br.com.mecaniQA.api.service;

import br.com.mecaniQA.api.dto.ItemPedidoRequestDTO;
import br.com.mecaniQA.api.dto.PedidoPecasRequestDTO;
import br.com.mecaniQA.api.dto.PedidoPecasResponseDTO;
import br.com.mecaniQA.api.exception.RecursoNaoEncontradoException;
import br.com.mecaniQA.api.exception.RegraNegocioException;
import br.com.mecaniQA.api.mapper.PedidoPecasMapper;
import br.com.mecaniQA.api.model.ItemPedido;
import br.com.mecaniQA.api.model.Peca;
import br.com.mecaniQA.api.model.PedidoPecas;
import br.com.mecaniQA.api.model.StatusPedidoPecas;
import br.com.mecaniQA.api.repository.PecaRepository;
import br.com.mecaniQA.api.repository.PedidoPecasRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PedidoPecasService {

    private final PedidoPecasRepository repository;
    private final PecaRepository pecaRepository;
    private final PedidoPecasMapper mapper;

    public PedidoPecasService(PedidoPecasRepository repository, PecaRepository pecaRepository,
                              PedidoPecasMapper mapper) {
        this.repository = repository;
        this.pecaRepository = pecaRepository;
        this.mapper = mapper;
    }

    @Transactional
    public PedidoPecasResponseDTO criar(PedidoPecasRequestDTO dto) {
        if (dto == null || dto.getItens() == null || dto.getItens().isEmpty()) {
            throw new RegraNegocioException("O pedido precisa ter ao menos um item.");
        }
        PedidoPecas pedido = new PedidoPecas();
        pedido.setObservacao(dto.getObservacao());
        pedido.setStatus(StatusPedidoPecas.ORCANDO);

        for (ItemPedidoRequestDTO itemDto : dto.getItens()) {
            if (itemDto.getPecaId() == null || itemDto.getQuantidade() == null || itemDto.getQuantidade() <= 0) {
                throw new RegraNegocioException("Cada item precisa de pecaId e quantidade maior que zero.");
            }
            Peca peca = pecaRepository.findById(itemDto.getPecaId())
                    .orElseThrow(() -> new RecursoNaoEncontradoException(
                            "Peça com ID " + itemDto.getPecaId() + " não encontrada."));
            ItemPedido item = new ItemPedido();
            item.setPeca(peca);
            item.setQuantidade(itemDto.getQuantidade());
            item.setPrecoUnitario(peca.getPrecoVenda());
            pedido.adicionarItem(item);
        }
        return mapper.toDTO(repository.save(pedido));
    }

    @Transactional(readOnly = true)
    public PedidoPecasResponseDTO buscarPorId(Long id) {
        return mapper.toDTO(obter(id));
    }

    @Transactional(readOnly = true)
    public List<PedidoPecasResponseDTO> listar() {
        return repository.findAll().stream().map(mapper::toDTO).toList();
    }

    @Transactional
    public PedidoPecasResponseDTO atualizarStatus(Long id, StatusPedidoPecas status) {
        PedidoPecas pedido = obter(id);
        pedido.setStatus(status);
        return mapper.toDTO(repository.save(pedido));
    }

    private PedidoPecas obter(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Pedido de peças " + id + " não encontrado."));
    }
}