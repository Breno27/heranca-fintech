package br.com.fintech.testes;

import br.com.fintech.dominio.controller.Meta;
import br.com.fintech.dominio.controller.Receita;
import br.com.fintech.dominio.controller.TipoRecebimento;
import br.com.fintech.dominio.controller.Usuario;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        //classe main para teste
        //crie no mínimo dois objetos

        Usuario usuario = new Usuario("breno", "breno@breno.com", "senha123");

        usuario.setMeta(new Meta("PC Gamer", 5000));

        System.out.println(usuario.getMeta().consultarMeta());

    }
}
