package br.com.ingressos.dominio;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SetorTest {

    @Test
    void criarSetorComCampoVazioOuNuloLancaErro() {
        assertThrows(IllegalArgumentException.class, () -> new Setor(null));
        assertThrows(IllegalArgumentException.class, () -> new Setor(""));
        assertThrows(IllegalArgumentException.class, () -> new Setor(" "));
    }

    @Test
    void adicionarAssentoRepetidoLancaErro() {
        Setor pista = new Setor("Pista");
        pista.adicionarAssento(new Assento("A1", "Pista"));

        assertThrows(IllegalArgumentException.class, () -> pista.adicionarAssento(new Assento("A1", "Pista")));
    }

    @Test
    void adicionarDoisAssentosDiferentesDeixaSetorComDois() {
        Setor pista = new Setor("Pista");

        pista.adicionarAssento(new Assento("A1", "Pista"));
        pista.adicionarAssento(new Assento("A2", "Pista"));

        assertEquals(2, pista.quantidadeDeAssentos());
    }

    @Test
    void assentosOrdenadosDevolveEmOrdemDeFileiraENumero() {
        Setor pista = new Setor("Pista");
        pista.adicionarAssento(new Assento("B1", "Pista"));
        pista.adicionarAssento(new Assento("A3", "Pista"));
        pista.adicionarAssento(new Assento("A1", "Pista"));

        List<Assento> ordenados = pista.assentosOrdenados();

        assertEquals("A1", ordenados.get(0).getCodigo());
        assertEquals("A3", ordenados.get(1).getCodigo());
        assertEquals("B1", ordenados.get(2).getCodigo());
    }

    @Test
    void assentosOrdenadosComparaNumeroComoNumeroENaoComoTexto() {
        Setor pista = new Setor("Pista");
        pista.adicionarAssento(new Assento("A10", "Pista"));
        pista.adicionarAssento(new Assento("A2", "Pista"));
        pista.adicionarAssento(new Assento("A1", "Pista"));

        List<Assento> ordenados = pista.assentosOrdenados();

        assertEquals("A1", ordenados.get(0).getCodigo());
        assertEquals("A2", ordenados.get(1).getCodigo());
        assertEquals("A10", ordenados.get(2).getCodigo());
    }

    @Test
    void assentosDisponiveisNaoIncluiOReservado() {
        Setor pista = new Setor("Pista");
        Assento a1 = new Assento("A1", "Pista");
        Assento a2 = new Assento("A2", "Pista");
        Assento a3 = new Assento("A3", "Pista");
        pista.adicionarAssento(a1);
        pista.adicionarAssento(a2);
        pista.adicionarAssento(a3);
        a2.reservar();

        List<Assento> disponiveis = pista.assentosDisponiveis();

        assertEquals(2, disponiveis.size());
        assertFalse(disponiveis.contains(a2));
    }
}
