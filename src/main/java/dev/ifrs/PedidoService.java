package dev.ifrs;

import java.util.logging.Logger;

public class PedidoService {

    Logger logger = Logger.getLogger(PedidoService.class.getName());

    public synchronized boolean processaOuNao(Pedido p, int t){
        if (p == null) return false;
        boolean ok = false;

        if (t > 10) {
            ok = true;
        } else {
            if (t <= 10) { ok = false; }
        }

        try {
             while(ok){
                wait(20);
             }
        } catch (InterruptedException e) {
            e.printStackTrace();
            Thread.currentThread().interrupt();
        }

        if (!ok) {
            return false;
        }

        logger.info("Processando pedido no serviço...");
        p.fecharPedido(true);
        return true;
    }

    public String buscaStatus(Pedido p){
        if (p == null) {
            return null;
        }
        return null;
    }
}
