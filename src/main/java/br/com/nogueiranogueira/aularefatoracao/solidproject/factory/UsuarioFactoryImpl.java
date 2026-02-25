package br.com.nogueiranogueira.aularefatoracao.solidproject.factory;

import br.com.nogueiranogueira.aularefatoracao.solidproject.dto.UsuarioDTO;
import br.com.nogueiranogueira.aularefatoracao.solidproject.model.Usuario;
import org.springframework.stereotype.Component;

@Component
public class UsuarioFactoryImpl implements UsuarioFactory {

    @Override
    public Usuario criarUsuario(UsuarioDTO dto) {
        String tipo = dto.tipo();

        if ("COMUM".equals(tipo)) {
            Usuario usuario = new Usuario(dto.nome(), dto.email(), dto.tipo());
            usuario.setPontos(0);
            return usuario;
        } else if ("VIP".equals(tipo)) {
            Usuario usuario = new Usuario(dto.nome(), dto.email(), dto.tipo());
            usuario.setPontos(100);
            return usuario;
        } else {
            throw new IllegalArgumentException("Tipo inválido");
        }
    }
}
