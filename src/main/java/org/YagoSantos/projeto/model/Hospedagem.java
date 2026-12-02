package org.YagoSantos.projeto.model;

import org.YagoSantos.projeto.enums.StatusHospedagem;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Hospedagem {
    private int id;
    private Cliente cliente;
    private Acomodacoes acomodacao;
    private LocalDateTime entradaPrevista;
    private LocalDateTime saidaPrevista;
    private LocalDateTime entradaReal;
    private LocalDateTime saidaReal;
    private StatusHospedagem status;
    private double valorTotal;

    public Hospedagem() {
    }

    public Hospedagem(int id, Cliente cliente, Acomodacoes acomodacao, LocalDateTime entradaPrevista, LocalDateTime saidaPrevista, LocalDateTime entradaReal, LocalDateTime saidaReal, StatusHospedagem status, double valorTotal) {
        this.id = id;
        this.cliente = cliente;
        this.acomodacao = acomodacao;
        this.entradaPrevista = entradaPrevista;
        this.saidaPrevista = saidaPrevista;
        this.entradaReal = entradaReal;
        this.saidaReal = saidaReal;
        this.status = status;
        this.valorTotal = valorTotal;
    }

    //Construtor para instanciar uma hospedagem
    public Hospedagem(Cliente cliente, Acomodacoes acomodacao, LocalDateTime entradaPrevista, LocalDateTime saidaPrevista) {
        this.cliente = cliente;
        this.acomodacao = acomodacao;
        this.entradaPrevista = entradaPrevista;
        this.saidaPrevista = saidaPrevista;
        this.status = StatusHospedagem.RESERVADA;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public StatusHospedagem getStatus() {
        return status;
    }

    public void setStatus(StatusHospedagem status) {
        this.status = status;
    }

    public LocalDateTime getSaidaReal() {
        return saidaReal;
    }

    public void setSaidaReal(LocalDateTime saidaReal) {
        this.saidaReal = saidaReal;
    }

    public LocalDateTime getEntradaReal() {
        return entradaReal;
    }

    public void setEntradaReal(LocalDateTime entradaReal) {
        this.entradaReal = entradaReal;
    }

    public LocalDateTime getSaidaPrevista() {
        return saidaPrevista;
    }

    public void setSaidaPrevista(LocalDateTime saidaPrevista) {
        this.saidaPrevista = saidaPrevista;
    }

    public LocalDateTime getEntradaPrevista() {
        return entradaPrevista;
    }

    public void setEntradaPrevista(LocalDateTime entradaPrevista) {
        this.entradaPrevista = entradaPrevista;
    }

    public Acomodacoes getAcomodacao() {
        return acomodacao;
    }

    public void setAcomodacao(Acomodacoes acomodacao) {
        this.acomodacao = acomodacao;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        Locale ptBR = new Locale("pt", "BR");
        StringBuilder sb = new StringBuilder();

        sb.append("\n--------------------------------------------------\n");
        sb.append(String.format("HOSPEDAGEM #%d | Status: %s%n",
                this.id,
                this.status != null ? this.status : "N/A"));
        sb.append("--------------------------------------------------\n");

        if (this.cliente != null) {
            sb.append(String.format("Hóspede: %s (CPF: %s)%n",
                    this.cliente.getNome(),
                    this.cliente.getCPF()));
        }

        if (this.acomodacao != null) {
            sb.append(String.format(ptBR, "Acomodação: Quarto %d (%s) - Diária: R$ %.2f%n",
                    this.acomodacao.getNumeroQuarto(),
                    this.acomodacao.getTipo(),
                    this.acomodacao.getPrecoDiaria()));
        }

        sb.append(String.format("Entrada Prevista: %s%n",
                this.entradaPrevista != null ? this.entradaPrevista.format(fmt) : "N/A"));
        sb.append(String.format("Saída Prevista:   %s%n",
                this.saidaPrevista != null ? this.saidaPrevista.format(fmt) : "N/A"));

        if (this.entradaReal != null) {
            sb.append(String.format("Check-in Real:    %s%n", this.entradaReal.format(fmt)));
        } else {
            sb.append("Entrada real:    Não realizado\n");
        }

        if (this.saidaReal != null) {
            sb.append(String.format("Check-out Real:   %s%n", this.saidaReal.format(fmt)));
        } else {
            sb.append("Saida real:   Em aberto\n");
        }

        if (this.valorTotal > 0) {
            sb.append(String.format(ptBR, "Valor Total Pago: R$ %.2f%n", this.valorTotal));
        }

        sb.append("--------------------------------------------------\n");

        return sb.toString();
    }
}
