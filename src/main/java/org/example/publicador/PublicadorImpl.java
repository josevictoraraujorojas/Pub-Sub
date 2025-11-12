package org.example.publicador;

import org.example.modelo.Mensagem;
import org.example.servico.ServicoPubSub;

/**
 * Implementação do publicador de promoções.
 * Cada loja usa esta classe para divulgar promoções.
 */
public class PublicadorImpl implements Publicador {

    @Override
    public void publicar(Mensagem mensagem, ServicoPubSub servicoPubSub) {
        servicoPubSub.adicionarMensagemNaFila(mensagem);
    }
}
