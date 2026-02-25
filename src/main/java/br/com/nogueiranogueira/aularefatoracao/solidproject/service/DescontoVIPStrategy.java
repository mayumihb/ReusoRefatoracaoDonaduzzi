package br.com.nogueiranogueira.aularefatoracao.solidproject.service;

import br.com.nogueiranogueira.aularefatoracao.solidproject.model.Usuario;
import br.com.nogueiranogueira.aularefatoracao.solidproject.model.UsuarioVIP;
import org.springframework.stereotype.Component;

@Component
public class DescontoVIPStrategy implements DescontoStrategy {

    @Override
    public int calcularDesconto(Usuario usuario) {
        if (usuario instanceof UsuarioVIP) {
            UsuarioVIP vip = (UsuarioVIP) usuario;
            if (!vip.isTemCartaoFidelidade()) {
                return 0;
            }
            return 10;
        }
        return 0;
    }
}
