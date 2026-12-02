package org.YagoSantos.projeto.model;

import java.time.LocalDateTime;

public class Consumo {
    private int id;
    private Produto produto;
    private Hospedagem hospedagem;
    private int quantidade;
    private LocalDateTime dataHora;
    private double precoUnitario;

    public Consumo() {}

    public Consumo(Produto produto, Hospedagem hospedagem, int quantidade, double precoUnitario) {
        this.produto = produto;
        this.hospedagem = hospedagem;
        this.quantidade = quantidade;
        this.dataHora = LocalDateTime.now();
        this.precoUnitario = precoUnitario;
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }

    public void setPrecoUnitario(double precoUnitario) {
        this.precoUnitario = precoUnitario;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public Hospedagem getHospedagem() {
        return hospedagem;
    }

    public void setHospedagem(Hospedagem hospedagem) {
        this.hospedagem = hospedagem;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
