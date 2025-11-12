package org.example;

import org.example.modelo.Mensagem;
import org.example.publicador.Publicador;
import org.example.publicador.PublicadorImpl;
import org.example.servico.ServicoPubSub;
import org.example.assinante.Assinante;
import org.example.assinante.AssinanteImpl;

/**
 * Classe principal para simular o sistema de notificações de promoções.
 */
public class Principal {
    public static void main(String[] args) {

        // Instancia as lojas (publicadores) e clientes (assinantes)
        Publicador lojaTecnologia = new PublicadorImpl();
        Publicador lojaRoupas = new PublicadorImpl();

        Assinante clienteAna = new AssinanteImpl();
        Assinante clienteBruno = new AssinanteImpl();
        Assinante clienteClara = new AssinanteImpl();

        ServicoPubSub servico = new ServicoPubSub();

        // Publica promoções
        lojaTecnologia.publicar(new Mensagem("Tecnologia", "Desconto de 30% em notebooks!"), servico);
        lojaTecnologia.publicar(new Mensagem("Tecnologia", "Promoção relâmpago de smartphones!"), servico);
        lojaRoupas.publicar(new Mensagem("Roupas", "Compre 2 e leve 3!"), servico);
        lojaRoupas.publicar(new Mensagem("Roupas", "Descontos de até 50% na nova coleção!"), servico);

        // Inscreve clientes em categorias
        clienteAna.adicionarAssinante("Tecnologia", servico);
        clienteBruno.adicionarAssinante("Roupas", servico);
        clienteClara.adicionarAssinante("Tecnologia", servico);
        clienteClara.adicionarAssinante("Roupas", servico);

        // Difunde promoções
        servico.difundir();

        // Exibe promoções recebidas
        System.out.println("\nPromoções da Ana:");
        clienteAna.exibirMensagens();

        System.out.println("\nPromoções do Bruno:");
        clienteBruno.exibirMensagens();

        System.out.println("\nPromoções da Clara:");
        clienteClara.exibirMensagens();
    }
}
