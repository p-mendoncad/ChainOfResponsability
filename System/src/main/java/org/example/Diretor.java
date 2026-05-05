package org.example;

public class Diretor extends Aprovador {
    public Diretor(Aprovador superior) {
        setSuperior(superior);
    }

    @Override
    public String getCargo() {
        return "Diretor";
    }

    @Override
    public double getLimiteAprovacao() {
        return 5000.0;
    }
}