package lojamusica.model;

import lojamusica.enums.StatusChamado;
import lojamusica.enums.TipoServico;
import lojamusica.exception.DadosInvalidosException;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Chamado = pedido de serviço com um luthier (e o agendamento dele).
 * O instrumento pode ser um do catálogo da loja OU um que o cliente já possui.
 */
public class Chamado {

    private int id;
    private String descricao;
    private TipoServico tipoServico;
    private LocalDateTime dataEmissao = LocalDateTime.now();
    private LocalDateTime dataAgendamento;
    private StatusChamado status = StatusChamado.ABERTO;
    private BigDecimal valor = BigDecimal.ZERO;
    private String instrumentoCliente;
    private Usuario usuario;
    private Instrumento instrumento;
    private Luthier luthier;

    public Chamado() {
    }

    public Chamado(Usuario usuario, Luthier luthier, TipoServico tipoServico,
                   String descricao, LocalDateTime dataAgendamento) {
        this.usuario = usuario;
        this.luthier = luthier;
        setTipoServico(tipoServico);
        setDescricao(descricao);
        this.dataAgendamento = dataAgendamento;
        if (luthier != null && dataAgendamento != null) {
            this.status = StatusChamado.AGENDADO;
        }
    }

    /** Regra do banco: precisa ter instrumento da loja OU o nome do instrumento do cliente. */
    public void validar() {
        if (usuario == null) {
            throw new DadosInvalidosException("O cliente é obrigatório.");
        }
        boolean semInstrumento = instrumento == null
                && (instrumentoCliente == null || instrumentoCliente.isBlank());
        if (semInstrumento) {
            throw new DadosInvalidosException("Informe o instrumento do chamado.");
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        if (descricao == null || descricao.isBlank()) {
            throw new DadosInvalidosException("Descreva o serviço desejado.");
        }
        this.descricao = descricao.trim();
    }

    public TipoServico getTipoServico() {
        return tipoServico;
    }

    public void setTipoServico(TipoServico tipoServico) {
        if (tipoServico == null) {
            throw new DadosInvalidosException("Escolha o tipo de serviço.");
        }
        this.tipoServico = tipoServico;
    }

    public LocalDateTime getDataEmissao() {
        return dataEmissao;
    }

    public void setDataEmissao(LocalDateTime dataEmissao) {
        this.dataEmissao = dataEmissao;
    }

    public LocalDateTime getDataAgendamento() {
        return dataAgendamento;
    }

    public void setDataAgendamento(LocalDateTime dataAgendamento) {
        this.dataAgendamento = dataAgendamento;
    }

    public StatusChamado getStatus() {
        return status;
    }

    public void setStatus(StatusChamado status) {
        this.status = status;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        if (valor == null || valor.signum() < 0) {
            throw new DadosInvalidosException("Valor inválido.");
        }
        this.valor = valor;
    }

    public String getInstrumentoCliente() {
        return instrumentoCliente;
    }

    public void setInstrumentoCliente(String instrumentoCliente) {
        this.instrumentoCliente = instrumentoCliente;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Instrumento getInstrumento() {
        return instrumento;
    }

    public void setInstrumento(Instrumento instrumento) {
        this.instrumento = instrumento;
    }

    public Luthier getLuthier() {
        return luthier;
    }

    public void setLuthier(Luthier luthier) {
        this.luthier = luthier;
    }
}
