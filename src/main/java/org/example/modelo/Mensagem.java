package org.example.modelo;

/**
 * Representa uma mensagem de promoção com categoria e descrição.
 */
public class Mensagem {
    private String categoria;
    private String descricao;

    public Mensagem() {}

    public Mensagem(String categoria, String descricao) {
        this.categoria = categoria;
        this.descricao = descricao;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
