package org.YagoSantos.projeto.model;

public class Cliente {
    private String nome;
    private String endereco;
    private String telefone;
    private String email;
    private String CPF;

    public Cliente(String nome, String endereco, String telefone, String email, String cpf) {
        this.nome = nome;
        this.endereco = endereco;
        this.telefone = telefone;
        this.email = email;
        this.CPF = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCPF() {
        return CPF;
    }

    public void setCPF(String CPF) {
        this.CPF = CPF;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("\n--------------------------------------------------\n");
        sb.append(String.format("CLIENTE: %s%n", this.nome != null ? this.nome : "N/A"));
        sb.append("--------------------------------------------------\n");
        sb.append(String.format("CPF:      %s%n", this.CPF != null ? this.CPF : "N/A"));
        sb.append(String.format("Telefone: %s%n", this.telefone != null ? this.telefone : "N/A"));
        sb.append(String.format("E-mail:   %s%n", this.email != null ? this.email : "N/A"));
        sb.append(String.format("Endereço: %s%n", this.endereco != null ? this.endereco : "N/A"));
        sb.append("--------------------------------------------------\n");

        return sb.toString();
    }
}
