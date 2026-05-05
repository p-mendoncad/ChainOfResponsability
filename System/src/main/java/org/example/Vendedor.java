package org.example;

public class Vendedor extends Aprovador {
    public Vendedor(Aprovador superior) {
        setSuperior(superior);
    }

    @Override
    public String getCargo() {
        return "Vendedor";
    }

    @Override
    public double getLimiteAprovacao() {
        return 500.0;
    }
}
