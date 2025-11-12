package org.example.assinante;

import org.example.servico.ServicoPubSub;

/**
 * Implementação concreta do assinante (cliente).
 */
public class AssinanteImpl extends Assinante {

    @Override
    public void adicionarAssinante(String categoria, ServicoPubSub servicoPubSub) {
        servicoPubSub.adicionarAssinante(categoria, this);
    }

    @Override
    public void removerAssinante(String categoria, ServicoPubSub servicoPubSub) {
        servicoPubSub.removerAssinante(categoria, this);
    }

    @Override
    public void obterMensagensPorCategoria(String categoria, ServicoPubSub servicoPubSub) {
        servicoPubSub.obterMensagensPorCategoria(categoria, this);
    }
}
