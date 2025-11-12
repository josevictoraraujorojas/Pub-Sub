package org.example.assinante;

import org.example.modelo.Mensagem;
import org.example.servico.ServicoPubSub;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe abstrata que representa um assinante (cliente).
 * Cada assinante pode receber notificações de promoções.
 */
public abstract class Assinante {

    // Armazena todas as mensagens (promoções) recebidas pelo assinante
    private List<Mensagem> mensagensDoAssinante = new ArrayList<>();

    public List<Mensagem> getMensagensDoAssinante() {
        return mensagensDoAssinante;
    }

    public void setMensagensDoAssinante(List<Mensagem> mensagensDoAssinante) {
        this.mensagensDoAssinante = mensagensDoAssinante;
    }

    // Inscreve o assinante em uma categoria de promoções
    public abstract void adicionarAssinante(String categoria, ServicoPubSub servicoPubSub);

    // Cancela a inscrição em uma categoria de promoções
    public abstract void removerAssinante(String categoria, ServicoPubSub servicoPubSub);

    // Solicita promoções específicas de uma categoria
    public abstract void obterMensagensPorCategoria(String categoria, ServicoPubSub servicoPubSub);

    // Exibe todas as promoções recebidas
    public void exibirMensagens() {
        for (Mensagem mensagem : mensagensDoAssinante) {
            System.out.println("Promoção [" + mensagem.getCategoria() + "]: " + mensagem.getDescricao());
        }
    }
}
