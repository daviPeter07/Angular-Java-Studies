package io.github.dp.planeja.dominio.cartao;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import io.github.dp.planeja.common.validation.CampoInvalido;
import io.github.dp.planeja.common.validation.ValidationResult;
import io.github.dp.planeja.dominio.cartao.dto.CartaoForm;

@Component
public class CartaoValidator {
  
  @Autowired
  private CartaoRepository repository;
  
  public ValidationResult validar(CartaoForm form, UUID id) {
    var result = ValidationResult.novo();

    var isListaNaoVazia = !repository.findByNomeAndNotId(form.nome(), id).isEmpty();
    if (isListaNaoVazia) {
      result.add(new CampoInvalido("nome", "Já existe um cartão com esse nome"));
    }
    return result;
  }
}
