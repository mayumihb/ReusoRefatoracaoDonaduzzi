package br.com.nogueiranogueira.aularefatoracao.solidproject.factory;

import br.com.nogueiranogueira.aularefatoracao.solidproject.dto.UsuarioDTO;
import br.com.nogueiranogueira.aularefatoracao.solidproject.model.Usuario;

public interface UsuarioFactory {
    Usuario criarUsuario(UsuarioDTO dto);
}
