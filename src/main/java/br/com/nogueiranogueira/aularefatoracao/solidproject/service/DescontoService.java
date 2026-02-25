package br.com.nogueiranogueira.aularefatoracao.solidproject.service;

import br.com.nogueiranogueira.aularefatoracao.solidproject.model.Usuario;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DescontoService {

    private final Map<String, DescontoStrategy> estrategias;

    public DescontoService(DescontoComumStrategy descontoComum, DescontoVIPStrategy descontoVIP) {
        estrategias = new HashMap<>();
        estrategias.put("COMUM", descontoComum);
        estrategias.put("VIP", descontoVIP);
    }

    public int calculaDescontoTotal(List<Usuario> usuarios) {
        return usuarios.stream()
                .mapToInt(usuario -> {
                    DescontoStrategy estrategia = estrategias.get(usuario.getTipo());
                    return estrategia != null ? estrategia.calcularDesconto(usuario) : 0;
                })
                .sum();
    }
}
