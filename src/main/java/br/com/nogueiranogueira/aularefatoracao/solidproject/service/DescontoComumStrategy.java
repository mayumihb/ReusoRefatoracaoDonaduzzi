package br.com.nogueiranogueira.aularefatoracao.solidproject.service;

import br.com.nogueiranogueira.aularefatoracao.solidproject.model.Usuario;
import org.springframework.stereotype.Component;

@Component
public class DescontoComumStrategy implements DescontoStrategy {

    @Override
    public int calcularDesconto(Usuario usuario) {
        return 0;
    }
}
