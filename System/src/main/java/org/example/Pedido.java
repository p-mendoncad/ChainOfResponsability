package org.example;

public class Pedido {
    private String nomeProduto;
    private double valorOriginal;
    private double valorDesconto;

    public Pedido(String nomeProduto, double valorOriginal, double valorDesconto) {
        this.nomeProduto = nomeProduto;
        this.valorOriginal = valorOriginal;
        this.valorDesconto = valorDesconto;
    }

    public double getValorOriginal() {
        return valorOriginal;
    }

    public double getValorDesconto() {
        return valorDesconto;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }
}
