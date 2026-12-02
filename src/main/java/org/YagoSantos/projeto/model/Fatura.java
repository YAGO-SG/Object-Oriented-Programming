package org.YagoSantos.projeto.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

public class Fatura {
    private int id;
    private Hospedagem hospedagem;
    private LocalDateTime dataEmissão;
    private int numDiarias;
    private double valorDiaria;
    private List<Consumo> itensConsumidos;
    private double valorConsumido;
    private double valorTotal;

    public Fatura() {};

    public Fatura(Hospedagem hospedagem) {
        this.hospedagem = hospedagem;
        this.dataEmissão = LocalDateTime.now();
        this.numDiarias = 0;
        this.valorDiaria = 0;
        this.itensConsumidos = null;
        this.valorConsumido = 0;
        this.valorTotal = 0;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Hospedagem getHospedagem() {
        return hospedagem;
    }

    public void setHospedagem(Hospedagem hospedagem) {
        this.hospedagem = hospedagem;
    }

    public LocalDateTime getDataEmissão() {
        return dataEmissão;
    }

    public void setDataEmissão(LocalDateTime dataEmissão) {
        this.dataEmissão = dataEmissão;
    }

    public int getNumDiarias() {
        return numDiarias;
    }

    public void setNumDiarias(int numDiarias) {
        this.numDiarias = numDiarias;
    }

    public double getValorDiaria() {
        return valorDiaria;
    }

    public void setValorDiaria(double valorDiaria) {
        this.valorDiaria = valorDiaria;
    }

    public List<Consumo> getItensConsumidos() {
        return itensConsumidos;
    }

    public void setItensConsumidos(List<Consumo> itensConsumidos) {
        this.itensConsumidos = itensConsumidos;
    }

    public double getValorConsumido() {
        return valorConsumido;
    }

    public void setValorConsumido(double valorConsumido) {
        this.valorConsumido = valorConsumido;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        Locale ptBR = new Locale("pt", "BR"); // Garante vírgula nos centavos (ex: R$ 250,00)
        StringBuilder sb = new StringBuilder();

        double subtotalDiarias = this.numDiarias * this.valorDiaria;

        sb.append("\n==================================================\n");
        sb.append("               FATURA DE HOSPEDAGEM               \n");
        sb.append("==================================================\n");
        sb.append(String.format(ptBR, "Fatura Nº: %d | Emissão: %s%n",
                this.id,
                this.dataEmissão != null ? this.dataEmissão.format(fmt) : "N/A"));

        if (this.hospedagem != null) {
            if (this.hospedagem.getCliente() != null) {
                sb.append(String.format("Hóspede: %s (CPF: %s)%n",
                        this.hospedagem.getCliente().getNome(),
                        this.hospedagem.getCliente().getCPF()));
            }
            if (this.hospedagem.getAcomodacao() != null) {
                sb.append(String.format("Acomodação: Quarto %d (%s)%n",
                        this.hospedagem.getAcomodacao().getNumeroQuarto(),
                        this.hospedagem.getAcomodacao().getTipo()));
            }
            if (this.hospedagem.getEntradaReal() != null) {
                sb.append(String.format("Check-in:  %s%n", this.hospedagem.getEntradaReal().format(fmt)));
            }
            if (this.hospedagem.getSaidaReal() != null) {
                sb.append(String.format("Check-out: %s%n", this.hospedagem.getSaidaReal().format(fmt)));
            }
        }

        sb.append("--------------------------------------------------\n");
        sb.append("DIÁRIAS:\n");
        sb.append(String.format(ptBR, "  %d diária(s) x R$ %.2f = R$ %.2f%n",
                this.numDiarias, this.valorDiaria, subtotalDiarias));
        sb.append("--------------------------------------------------\n");
        sb.append("ITENS CONSUMIDOS:\n");

        if (this.itensConsumidos == null || this.itensConsumidos.isEmpty()) {
            sb.append("  Nenhum consumo registrado.\n");
        } else {
            for (Consumo c : this.itensConsumidos) {
                double subtotalItem = c.getQuantidade() * c.getPrecoUnitario();
                String nomeProduto = (c.getProduto() != null) ? c.getProduto().getNome() : "Produto";
                sb.append(String.format(ptBR, "  - %-20s | %dx R$ %.2f = R$ %.2f%n",
                        nomeProduto,
                        c.getQuantidade(),
                        c.getPrecoUnitario(),
                        subtotalItem));
            }
        }

        sb.append(String.format(ptBR, "Subtotal Consumo: R$ %.2f%n", this.valorConsumido));
        sb.append("==================================================\n");
        sb.append(String.format(ptBR, "VALOR TOTAL A PAGAR: R$ %.2f%n", this.valorTotal));
        sb.append("==================================================\n");

        return sb.toString();
    }
}
