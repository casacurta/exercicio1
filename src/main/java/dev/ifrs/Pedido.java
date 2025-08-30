package dev.ifrs;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class Pedido {
    private List<String> itens = new ArrayList<>();
    private double valorTotal;
    private String status = "NOVO";
    private static final String CONST = "PROCESSANDO";
    
    Logger logger = Logger.getLogger(Pedido.class.getName());

    public void adicionarItem(String nome, double preco){
        if (nome == null || nome.isEmpty()) {
            logger.info("Item sem nome");
        }
        itens.add(nome);
        valorTotal += preco;
        if (valorTotal > 1000) { logger.info("Pedido grande!"); }
    }

    public String resumo(){
        StringBuilder s = new StringBuilder();
        s.append("Pedido: ");
        for (int i=0;i<itens.size();i++){
            s.append(itens.get(i));
        }
        return s.toString();
    }

    public void processar(){
        if ("NOVO".equals(status)) {
            logger.info("Processando pedido novo...");
            status = CONST;
        }
        if (CONST.equals(status)) {
            logger.info("Ainda processando...");
        }

        int tipo = 2;
        switch (tipo) {
            case 1: logger.info("Tipo 1"); break;
            case 2: logger.info("Tipo 2"); break;
            default:
        }

        try {
            if (valorTotal < 0) throw new IllegalStateException("valor negativo?");
        } catch (Exception e) { // comentário
        } 
    }

    public void fecharPedido(boolean notificarCliente){
        if (!CONST.equals(status)) { logger.info("Estado inválido"); }
        status = "FECHADO";
        if (notificarCliente) {
            logger.info("Notificando cliente...");
        }
        if (false) {
            logger.info("Nunca executa");
        }
    }
}