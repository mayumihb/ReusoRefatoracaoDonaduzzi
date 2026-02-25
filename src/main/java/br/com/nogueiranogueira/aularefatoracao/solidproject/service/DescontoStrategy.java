package br.com.nogueiranogueira.aularefatoracao.solidproject.service;

import br.com.nogueiranogueira.aularefatoracao.solidproject.model.Usuario;

public interface DescontoStrategy {
    int calcularDesconto(Usuario usuario);
}
