package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DescontoTest {

    private Vendedor vendedor;
    private Gerente gerente;
    private Diretor diretor;

    @BeforeEach
    void setUp() {
        diretor = new Diretor(null);
        gerente = new Gerente(diretor);
        vendedor = new Vendedor(gerente);
    }

    @Test
    void vendedorDeveAprovarDescontoBaixo() {
        Pedido pedido = new Pedido("Teclado", 800.0, 500.0);
        String resultado = vendedor.processarPedido(pedido);

        assertTrue(resultado.contains("aprovado pelo Vendedor"));
    }

    @Test
    void gerenteDeveAprovarDescontoMedio() {
        Pedido pedido = new Pedido("Monitor", 1500.0, 2000.0);
        String resultado = vendedor.processarPedido(pedido);
        assertTrue(resultado.contains("aprovado pelo Gerente"));
    }

    @Test
    void diretorDeveAprovarDescontoAlto() {
        Pedido pedido = new Pedido("Servidor", 20000.0, 5000.0);
        String resultado = vendedor.processarPedido(pedido);

        assertTrue(resultado.contains("aprovado pelo Diretor"));
    }

    @Test
    void vendedorNaoDeveAprovarAcimaDoLimite() {
        Pedido pedido = new Pedido("Webcam", 1000.0, 501.00);
        String resultado = vendedor.processarPedido(pedido);
        assertTrue(resultado.contains("aprovado pelo Gerente"));
    }

    @Test
    void gerenteNaoDeveAprovarAcimaDoLimite() {
        Pedido pedido = new Pedido("Geladeira", 5000.0, 2001.00);
        String resultado = vendedor.processarPedido(pedido);
        assertTrue(resultado.contains("aprovado pelo Diretor"));
    }

    @Test
    void deveNegarDescontoAcimaDoLimiteMaximo() {
        Pedido pedido = new Pedido("Carro da Empresa", 80000.0, 5001.0);
        String resultado = diretor.processarPedido(pedido);

        assertTrue(resultado.contains("REPROVADO"));
    }
}