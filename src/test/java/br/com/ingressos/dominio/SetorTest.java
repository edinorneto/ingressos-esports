package br.com.ingressos.dominio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class SetorTest {

    private Setor pista;

    @BeforeEach
    void prepararSetor() {
        pista = new Setor("Pista");
    }

    @Test
    void criarSetorComCampoVazioOuNuloLancaErro() {
        assertThrows(IllegalArgumentException.class, () -> new Setor(null));
        assertThrows(IllegalArgumentException.class, () -> new Setor(""));
        assertThrows(IllegalArgumentException.class, () -> new Setor(" "));
    }

    @Test
    void adicionarAssentoRepetidoLancaErro() {
        pista.adicionarAssento(new Assento("A1", "Pista"));

        assertThrows(IllegalArgumentException.class, () -> pista.adicionarAssento(new Assento("A1", "Pista")));
    }

    @Test
    void adicionarDoisAssentosDiferentesDeixaSetorComDois() {
        pista.adicionarAssento(new Assento("A1", "Pista"));
        pista.adicionarAssento(new Assento("A2", "Pista"));

        assertEquals(2, pista.quantidadeDeAssentos());
    }

    @Test
    void assentosOrdenadosDevolveEmOrdemDeFileiraENumero() {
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

    @Test
    void setorSemAssentosDevolveListaVazia() {
        List<Assento> disponiveis = pista.assentosDisponiveis();

        assertTrue(disponiveis.isEmpty());
    }

    @Test
    void setorComTodosAssentosVendidosDevolveListaVazia() {
        Assento a1 = new Assento("A1", "Pista");
        Assento a2 = new Assento("A2", "Pista");
        Assento a3 = new Assento("A3", "Pista");
        pista.adicionarAssento(a1);
        pista.adicionarAssento(a2);
        pista.adicionarAssento(a3);

        a1.reservar();
        a2.reservar();
        a3.reservar();

        a1.vender();
        a2.vender();
        a3.vender();

        List<Assento> disponiveis = pista.assentosDisponiveis();

        assertTrue(disponiveis.isEmpty());
    }

    @Test
    void assentosDisponiveisVemEmOrdemSemOReservado() {
        Assento b1 = new Assento("B1", "Pista");
        Assento a3 = new Assento("A3", "Pista");
        Assento a1 = new Assento("A1", "Pista");
        Assento a2 = new Assento("A2", "Pista");
        pista.adicionarAssento(b1);
        pista.adicionarAssento(a3);
        pista.adicionarAssento(a1);
        pista.adicionarAssento(a2);
        a2.reservar();

        List<Assento> disponiveis = pista.assentosDisponiveis();

        assertEquals(List.of(a1, a3, b1), disponiveis);
    }

    @Test
    void contagemPorStatusContaUmDeCada() {
        Assento a1 = new Assento("A1", "Pista");
        Assento a2 = new Assento("A2", "Pista");
        Assento a3 = new Assento("A3", "Pista");
        pista.adicionarAssento(a1);
        pista.adicionarAssento(a2);
        pista.adicionarAssento(a3);
        a2.reservar();
        a3.reservar();
        a3.vender();

        Map<StatusAssento, Long> contagem = pista.contagemPorStatus();

        assertEquals(1L, contagem.get(StatusAssento.DISPONIVEL));
        assertEquals(1L, contagem.get(StatusAssento.RESERVADO));
        assertEquals(1L, contagem.get(StatusAssento.VENDIDO));
    }

    @Test
    void contagemPorStatusNaoPodeSerAlterada() {
        Map<StatusAssento, Long> contagem = pista.contagemPorStatus();

        assertThrows(UnsupportedOperationException.class, () -> contagem.put(StatusAssento.VENDIDO, 999L));
    }
}
