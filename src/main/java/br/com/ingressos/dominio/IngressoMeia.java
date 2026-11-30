package br.com.ingressos.dominio;

public class IngressoMeia extends Ingresso {

    private final String documento;

    public IngressoMeia(String codigo, String nomeEvento, String setor, double precoBase, String documento) {
        super(codigo, nomeEvento, setor, precoBase);
        if (documento == null || documento.isBlank()) {
            throw new IllegalArgumentException("Documento da meia-entrada é obrigatório.");
        }
        this.documento = documento;
    }

    public String getDocumento() {
        return documento;
    }

    @Override
    public double calcularPreco() {
        double preco = getPrecoBase();

        return preco / 2;
    }
}
