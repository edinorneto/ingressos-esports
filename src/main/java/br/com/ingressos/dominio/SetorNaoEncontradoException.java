package br.com.ingressos.dominio;

public class SetorNaoEncontradoException extends RuntimeException {
    public SetorNaoEncontradoException(String nomeDoSetor, String nomeDoEvento) {
        super("Setor " + nomeDoSetor + " não existe no evento " + nomeDoEvento + ".");
    }
}
