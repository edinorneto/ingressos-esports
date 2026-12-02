package br.com.ingressos.dominio;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Setor {
    private final String nome;
    private final Set<Assento> assentos = new HashSet<>();

    public Setor(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome do setor é obrigatório.");
        }
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void adicionarAssento(Assento assento) {
        boolean entrou = assentos.add(assento);
        if (!entrou) {
            throw new IllegalArgumentException("Assento " + assento.getCodigo() + " já existe no setor " + nome + ".");
        }
    }

    public int quantidadeDeAssentos() {
        return assentos.size();
    }

    public List<Assento> assentosOrdenados() {
        List<Assento> ordenados = new ArrayList<>(assentos);
        ordenados.sort(Comparator.comparing(Assento::getFileira)
                .thenComparing(Assento::getNumero));
        return ordenados;
    }

    public List<Assento> assentosDisponiveis() {
        return assentosOrdenados().stream()
                .filter(assento -> assento.getStatus() == StatusAssento.DISPONIVEL)
                .toList();
    }
}
