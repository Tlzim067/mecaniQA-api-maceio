package br.com.mecaniQA.api.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "ordem_servico")
public class OrdemServico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codigo;

    @Column(nullable = false, length = 500)
    private String descricao;

    @Column(nullable = false, length = 120)
    private String cliente;

    @Column(nullable = false, length = 120)
    private String veiculo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private StatusOrdemServico status;

    @ManyToMany
    @JoinTable(
            name = "ordem_servico_servico",
            joinColumns = @JoinColumn(name = "ordem_servico_id"),
            inverseJoinColumns = @JoinColumn(name = "servico_id")
    )
    private Set<Servico> servicos = new HashSet<>();

    public OrdemServico() {
    }

    public OrdemServico(Long codigo, String descricao, String cliente, String veiculo, StatusOrdemServico status) {
        this.codigo = codigo;
        this.descricao = descricao;
        this.cliente = cliente;
        this.veiculo = veiculo;
        this.status = status;
    }

    private OrdemServico(OrdemServicoBuilder builder) {
        this.codigo = builder.codigo;
        this.descricao = builder.descricao;
        this.cliente = builder.cliente;
        this.veiculo = builder.veiculo;
        this.status = builder.status;
        if (builder.servicos != null) {
            this.servicos = builder.servicos;
        }
    }

    public Long getCodigo() { return codigo; }
    public void setCodigo(Long codigo) { this.codigo = codigo; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente = cliente; }
    public String getVeiculo() { return veiculo; }
    public void setVeiculo(String veiculo) { this.veiculo = veiculo; }
    public StatusOrdemServico getStatus() { return status; }
    public void setStatus(StatusOrdemServico status) { this.status = status; }
    public Set<Servico> getServicos() { return servicos; }
    public void setServicos(Set<Servico> servicos) { this.servicos = servicos; }

    public static OrdemServicoBuilder builder() {
        return new OrdemServicoBuilder();
    }

    public static class OrdemServicoBuilder {
        private Long codigo;
        private String descricao;
        private String cliente;
        private String veiculo;
        private StatusOrdemServico status;
        private Set<Servico> servicos = new HashSet<>();

        public OrdemServicoBuilder codigo(Long codigo) { this.codigo = codigo; return this; }
        public OrdemServicoBuilder descricao(String descricao) { this.descricao = descricao; return this; }
        public OrdemServicoBuilder cliente(String cliente) { this.cliente = cliente; return this; }
        public OrdemServicoBuilder veiculo(String veiculo) { this.veiculo = veiculo; return this; }
        public OrdemServicoBuilder status(StatusOrdemServico status) { this.status = status; return this; }
        public OrdemServicoBuilder servicos(Set<Servico> servicos) { this.servicos = servicos; return this; }

        public OrdemServico build() {
            return new OrdemServico(this);
        }
    }
}