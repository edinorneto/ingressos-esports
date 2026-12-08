package br.com.ingressos.dominio;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EventoTest {

    @Test
    void criarEventoComCampoVazioOuNuloLancaErro() {
        assertThrows(IllegalArgumentException.class, () -> new Evento(null));
        assertThrows(IllegalArgumentException.class, () -> new Evento(""));
        assertThrows(IllegalArgumentException.class, () -> new Evento(" "));
    }

    @Test
    void adicionarSetorNuloLancaErro() {
        Evento finalCblol = new Evento("Final CBLOL");

        assertThrows(IllegalArgumentException.class, () -> finalCblol.adicionarSetor(null));
    }

    @Test
    void adicionarSetorComNomeRepetidoLancaErro() {
        Evento finalCblol = new Evento("Final CBLOL");
        finalCblol.adicionarSetor(new Setor("VIP"));

        assertThrows(IllegalArgumentException.class,
                () -> finalCblol.adicionarSetor(new Setor("VIP")));
    }

    @Test
    void buscarSetorPeloNomeDevolveOSetorCerto() {
        Evento finalCblol = new Evento("Final CBLOL");
        finalCblol.adicionarSetor(new Setor("Pista"));

        Setor encontrado = finalCblol.buscarSetor("Pista");

        assertEquals("Pista", encontrado.getNome());
    }

    @Test
    void buscarSetorInexistenteLancaErro() {
        Evento finalCblol = new Evento("Final CBLOL");
        finalCblol.adicionarSetor(new Setor("Pista"));

        assertThrows(SetorNaoEncontradoException.class, () -> finalCblol.buscarSetor("Camarote"));
    }

    @Test
    void totalAssentosDisponiveisSomaTodosOsSetores() {
        Evento evento = new Evento("Final do CBLOL");
        Setor pista = new Setor("Pista");
        Setor camarote = new Setor("Camarote");
        pista.adicionarAssento(new Assento("A1", "Pista"));
        pista.adicionarAssento(new Assento("A2", "Pista"));
        Assento c1 = new Assento("A1", "Camarote");
        camarote.adicionarAssento(c1);
        camarote.adicionarAssento(new Assento("A2", "Camarote"));
        c1.reservar();
        evento.adicionarSetor(pista);
        evento.adicionarSetor(camarote);

        int total = evento.totalAssentosDisponiveis();

        assertEquals(3, total);
    }
}
