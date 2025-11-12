package org.example.publicador;

import org.example.modelo.Mensagem;
import org.example.servico.ServicoPubSub;

/**
 * Interface que define o comportamento de um publicador de promoções.
 */
public interface Publicador {
    void publicar(Mensagem mensagem, ServicoPubSub servicoPubSub);
}
