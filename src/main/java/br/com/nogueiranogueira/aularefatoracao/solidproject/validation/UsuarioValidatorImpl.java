package br.com.nogueiranogueira.aularefatoracao.solidproject.validation;

import br.com.nogueiranogueira.aularefatoracao.solidproject.dto.UsuarioDTO;
import org.springframework.stereotype.Component;

@Component
public class UsuarioValidatorImpl implements UsuarioValidator {

    @Override
    public void validar(UsuarioDTO dto) {
        validarEmail(dto.email());
        if ("VIP".equals(dto.tipo())) {
            validarIdade(dto.idade());
        }
    }

    private void validarEmail(String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("E-mail inválido");
        }
    }

    private void validarIdade(int idade) {
        if (idade < 18) {
            throw new IllegalArgumentException("Usuário deve ser maior de idade");
        }
    }
}
