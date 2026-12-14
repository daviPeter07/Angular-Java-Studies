package io.github.dp.planeja.dominio.cartao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import io.github.dp.planeja.common.validation.CampoInvalido;
import io.github.dp.planeja.common.validation.ValidationResult;
import io.github.dp.planeja.dominio.cartao.dto.CartaoForm;

@Component
public class CartaoValidator {
  
  @Autowired
  private CartaoRepository repository;
  
  public ValidationResult validar(CartaoForm form) {
    var result = ValidationResult.novo();

    if (repository.findByNome(form.nome()).isPresent()) {
      result.add(new CampoInvalido("nome", "Já existe um cartão com esse nome"));
    }
    return result;
  }
}
