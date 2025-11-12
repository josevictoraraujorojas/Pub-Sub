package org.example.servico;

import org.example.modelo.Mensagem;
import org.example.assinante.Assinante;

import java.util.*;

/**
 * Serviço responsável por gerenciar a comunicação entre lojas (publicadores)
 * e clientes (assinantes) através do padrão Publish/Subscribe.
 */
public class ServicoPubSub {

    // Mapeia categorias de promoções para seus assinantes
    private Map<String, Set<Assinante>> mapaAssinantesPorCategoria = new HashMap<>();

    // Armazena as mensagens publicadas (promoções) antes da difusão
    private Queue<Mensagem> filaDeMensagens = new LinkedList<>();

    // Adiciona uma nova promoção à fila
    public void adicionarMensagemNaFila(Mensagem mensagem) {
        filaDeMensagens.add(mensagem);
    }

    // Adiciona um assinante a uma categoria
    public void adicionarAssinante(String categoria, Assinante assinante) {
        mapaAssinantesPorCategoria
                .computeIfAbsent(categoria, k -> new HashSet<>())
                .add(assinante);
    }

    // Remove um assinante de uma categoria
    public void removerAssinante(String categoria, Assinante assinante) {
        if (mapaAssinantesPorCategoria.containsKey(categoria)) {
            mapaAssinantesPorCategoria.get(categoria).remove(assinante);
        }
    }

    // Difunde todas as promoções da fila para os assinantes das respectivas categorias
    public void difundir() {
        if (filaDeMensagens.isEmpty()) {
            System.out.println("Nenhuma nova promoção disponível no momento.");
            return;
        }

        while (!filaDeMensagens.isEmpty()) {
            Mensagem mensagem = filaDeMensagens.remove();
            String categoria = mensagem.getCategoria();

            Set<Assinante> assinantesDaCategoria = mapaAssinantesPorCategoria.get(categoria);
            if (assinantesDaCategoria != null) {
                for (Assinante assinante : assinantesDaCategoria) {
                    List<Mensagem> mensagens = assinante.getMensagensDoAssinante();
                    mensagens.add(mensagem);
                    assinante.setMensagensDoAssinante(mensagens);
                }
            }
        }
    }

    // Envia promoções específicas de uma categoria para um assinante
    public void obterMensagensPorCategoria(String categoria, Assinante assinante) {
        if (filaDeMensagens.isEmpty()) {
            System.out.println("Nenhuma nova promoção disponível.");
            return;
        }

        Queue<Mensagem> filaTemp = new LinkedList<>(filaDeMensagens);
        filaDeMensagens.clear();

        while (!filaTemp.isEmpty()) {
            Mensagem mensagem = filaTemp.remove();

            if (mensagem.getCategoria().equalsIgnoreCase(categoria)) {
                Set<Assinante> assinantesDaCategoria = mapaAssinantesPorCategoria.get(categoria);
                if (assinantesDaCategoria != null && assinantesDaCategoria.contains(assinante)) {
                    List<Mensagem> mensagens = assinante.getMensagensDoAssinante();
                    mensagens.add(mensagem);
                    assinante.setMensagensDoAssinante(mensagens);
                }
            }
        }
    }
}
