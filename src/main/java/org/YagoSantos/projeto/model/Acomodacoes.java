package org.YagoSantos.projeto.model;

import org.YagoSantos.projeto.enums.StatusAcomodações;
import org.YagoSantos.projeto.enums.TiposAcomodações;

public class Acomodacoes {
    private int numeroQuarto;
    private double precoDiaria;
    private int capacidade;
    private StatusAcomodações status;
    private TiposAcomodações tipo;

    public Acomodacoes(int numeroQuarto, double precoDiaria, int capacidade, StatusAcomodações status, TiposAcomodações tipo) {
        this.numeroQuarto = numeroQuarto;
        this.precoDiaria = precoDiaria;
        this.capacidade = capacidade;
        this.status = status;
        this.tipo = tipo;
    }

    public TiposAcomodações getTipo() {
        return tipo;
    }

    public void setTipo(TiposAcomodações tipo) {
        this.tipo = tipo;
    }

    public StatusAcomodações getStatus() {
        return status;
    }

    public void setStatus(StatusAcomodações status) {
        this.status = status;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }

    public double getPrecoDiaria() {
        return precoDiaria;
    }

    public void setPrecoDiaria(double precoDiaria) {
        this.precoDiaria = precoDiaria;
    }

    public int getNumeroQuarto() {
        return numeroQuarto;
    }

    public void setNumeroQuarto(int numeroQuarto) {
        this.numeroQuarto = numeroQuarto;
    }
}
