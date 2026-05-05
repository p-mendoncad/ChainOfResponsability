package org.example;

public class Gerente extends Aprovador {
    public Gerente(Aprovador superior) {
        setSuperior(superior);
    }

    @Override
    public String getCargo() {
        return "Gerente";
    }

    @Override
    public double getLimiteAprovacao() {
        return 2000.0;
    }
}
