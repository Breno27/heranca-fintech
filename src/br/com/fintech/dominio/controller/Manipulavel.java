package br.com.fintech.dominio.controller;

import java.util.List;

public interface Manipulavel {
    void adicionar();
    void editar();
    boolean excluir();
    List consultar();
}
