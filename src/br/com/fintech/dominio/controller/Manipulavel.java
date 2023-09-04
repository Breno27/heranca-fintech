package br.com.fintech.dominio.controller;

public interface Manipulavel {
//provavelmente vou perder essa duvida no momento de fazer, porém, os metodos de retorno vazio posso usar para criar objetos normalmente
    // e serem implementados da maneira em todas as classes utilizaveis ?
    void adicionar();
    void editar();
    boolean excluir();
    void consultar();
}
