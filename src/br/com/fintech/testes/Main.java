package br.com.fintech.testes;

import br.com.fintech.dominio.controller.Receita;
import br.com.fintech.dominio.controller.TipoRecebimento;
import br.com.fintech.dominio.controller.Usuario;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        //classe main para teste
        //crie no mínimo dois objetos

        Usuario usuario = new Usuario("breno", "breno@breno.com", "senha123");

        System.out.println(usuario.getNome() + "\n" + usuario.getEmail());
        System.out.println(usuario);

        usuario.editarPerfil(usuario,"breno fernandes", "breno.breno@breno.com", "senha123");

        System.out.println(usuario.getNome() + "\n" + usuario.getEmail());
        System.out.println(usuario);

        usuario.editarPerfil(usuario,"breno fernandes", "breno.breno@breno.com", "senha123");

        System.out.println(usuario.getNome() + "\n" + usuario.getEmail());
        System.out.println(usuario);
    }
}
