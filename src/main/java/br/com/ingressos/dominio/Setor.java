package br.com.ingressos.dominio;

import java.util.*;
import java.util.stream.Collectors;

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

    public Map<StatusAssento, Long> contagemPorStatus() {
        Map<StatusAssento, Long> contagem = new HashMap<>(
                assentos.stream()
                        .collect(Collectors.groupingBy(Assento::getStatus, Collectors.counting())));
        for (StatusAssento status : StatusAssento.values()) {
            contagem.putIfAbsent(status, 0L);
        }
        return Map.copyOf(contagem);
    }
}
