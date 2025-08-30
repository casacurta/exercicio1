package dev.ifrs;

import java.util.Date;
import java.util.logging.Logger;

public class Cliente {
    private String nome;
    private String email;
    private int idade;
    Date cadastro;

    Logger logger = Logger.getLogger(Cliente.class.getName());
 


    public Cliente(String n, String e, int i) {
        this.nome = n;
        this.email = e;
        this.idade = i;
        this.cadastro = new Date();
        
    }

    public boolean valida() {
        if (nome == null || email == null) {
            logger.info("Dados inválidos");
            return false;
        }
        if (nome.equals("")) {
            logger.info("Nome vazio");
        }
        if (idade < 0 || idade > 200) {
            logger.info("Idade estranha");
        }
        return true;
    }

    public String getEmail() {
        if (email == null) {
            email = "";
        }
        return email.trim();
    }

    @Override
    public boolean equals(Object o){
        if (o instanceof Cliente) {
            Cliente c = (Cliente) o;
            return this.email == c.email;
        }
        return false;
    }

    @Override
    public int hashCode(){
        return 42;
    }

    public void atualiza(){ // comentário
     }
}
