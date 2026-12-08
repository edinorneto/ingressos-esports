package br.com.ingressos.dominio;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.DoubleStream;

import static org.junit.jupiter.api.Assertions.*;

class IngressoTest {

    @Test
    void criarIngressoComCampoVazioOuNuloLancaErro() {
        assertThrows(IllegalArgumentException.class, () -> new IngressoInteira(null, "Final CBLOL", "Pista", 300.0));
        assertThrows(IllegalArgumentException.class, () -> new IngressoInteira("C01", "", "Pista", 300.0));
        assertThrows(IllegalArgumentException.class, () -> new IngressoInteira("C01", "Final CBLOL", " ", 300.0));
    }

    @Test
    void criarMeiaSemDocumentoLancaErro() {
        assertThrows(IllegalArgumentException.class, () -> new IngressoMeia("C02", "Final CBLOL", "Pista", 300.0, null));
        assertThrows(IllegalArgumentException.class, () -> new IngressoMeia("C02", "Final CBLOL", "Pista", 300.0, " "));
    }

    @Test
    void criarVipSemBeneficioLancaErro() {
        assertThrows(IllegalArgumentException.class, () -> new IngressoVip("C03", "Final CBLOL", "Camarote", 300.0, 150.0, null));
        assertThrows(IllegalArgumentException.class, () -> new IngressoVip("C03", "Final CBLOL", "Camarote", 300.0, 150.0, ""));
    }

    @Test
    void precoBaseNegativoLancaErroEZeroEhPermitido() {
        assertThrows(IllegalArgumentException.class, () -> new IngressoInteira("C04", "Final CBLOL", "Pista", -1));
        assertDoesNotThrow(() -> new IngressoInteira("C05", "Final CBLOL", "Pista", 0));
    }

    @Test
    void taxaVipZeroLancaErroEPositivaEhPermitida() {
        assertThrows(IllegalArgumentException.class, () -> new IngressoVip("C03", "Final CBLOL", "Camarote", 300.0, 0, "Open Bar"));
        assertDoesNotThrow(() -> new IngressoVip("C03", "Final CBLOL", "Camarote", 300.0, 0.01, "Open Bar"));
    }

    @Test
    void inteiraCobraOPrecoBase() {
        Ingresso ingresso = new IngressoInteira("C08", "Final CBLOL", "Pista", 300.0);

        assertEquals(300.0, ingresso.calcularPreco());
    }

    @Test
    void meiaCobraMetadeDoPrecoBase() {
        Ingresso ingresso = new IngressoMeia("C09", "Final CBLOL", "Pista", 300.0, "RG 1234567");

        assertEquals(150.0, ingresso.calcularPreco());
    }

    @Test
    void vipCobraPrecoBaseMaisTaxa() {
        Ingresso ingresso = new IngressoVip("C10", "Final CBLOL", "Camarote", 300.0, 150.0, "Open Bar");

        assertEquals(450.0, ingresso.calcularPreco());
    }

    @Test
    void ingressosOrdenadosDoMaisBaratoParaOMaisCaroComDesempatePorCodigo() {
        List<Ingresso> ingressos = new ArrayList<>(List.of(
                new IngressoVip("C03", "Final CBLOL", "Camarote", 300.0, 150.0, "Open Bar"),  // 450
                new IngressoInteira("C02", "Final CBLOL", "Pista", 150.0),                     // 150
                new IngressoMeia("C01", "Final CBLOL", "Pista", 300.0, "RG 1234567")));        // 150

        ingressos.sort(Comparator.comparingDouble(Ingresso::calcularPreco)
                .thenComparing(Ingresso::getCodigo));

        assertEquals("C01", ingressos.get(0).getCodigo());
        assertEquals("C02", ingressos.get(1).getCodigo());
        assertEquals("C03", ingressos.get(2).getCodigo());
    }

    @Test
    void totalDoCarrinhoSomaOPrecoFinalDeCadaIngresso() {
        List<Ingresso> carrinho = List.of(
                new IngressoInteira("C01", "Final CBLOL", "Pista", 300.0),
                new IngressoMeia("C02", "Final CBLOL", "Pista", 300.0, "Estudante"),
                new IngressoVip("C03", "Final CBLOL", "Camarote", 200.0, 75.0, "Meet & greet"));

        double total = carrinho.stream()
                .mapToDouble(Ingresso::calcularPreco)
                .sum();

        assertEquals(725.0, total);
    }

    @Test
    void vipSomaTaxaAoPrecoBaseSemPerderCentavo() {
        // prepara
        Ingresso vip = new IngressoVip("C12", "CBLOL - Final", "Camarote",
                250.10, 150.20, "Lounge exclusivo");

        // executa
        double preco = vip.calcularPreco();

        // verifica
        assertEquals(400.30, preco);
    }
}
