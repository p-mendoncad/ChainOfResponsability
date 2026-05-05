package org.example;

public abstract class Aprovador {
    protected Aprovador superior;

    public void setSuperior(Aprovador superior) {
        this.superior = superior;
    }

    public abstract String getCargo();
    public abstract double getLimiteAprovacao();

    public String processarPedido(Pedido pedido) {
        if (pedido.getValorDesconto() <= getLimiteAprovacao()) {
            return "O desconto de R$" + pedido.getValorDesconto() +
                    " no produto " + pedido.getNomeProduto() +
                    " foi aprovado pelo " + getCargo();
        } else {
            if (superior != null) {
                return superior.processarPedido(pedido);
            }
            return "Desconto de R$" + pedido.getValorDesconto() + " REPROVADO: Acima do limite máximo.";
        }
    }
}