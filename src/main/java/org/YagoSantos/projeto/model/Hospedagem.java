package org.YagoSantos.projeto.model;

import org.YagoSantos.projeto.enums.StatusHospedagem;

import java.time.LocalDateTime;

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
}
