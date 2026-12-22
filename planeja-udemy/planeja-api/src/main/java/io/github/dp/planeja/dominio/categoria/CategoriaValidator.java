package io.github.dp.planeja.dominio.categoria;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import io.github.dp.planeja.common.validation.CampoInvalido;
import io.github.dp.planeja.common.validation.ValidationResult;
import io.github.dp.planeja.dominio.categoria.dto.CategoriaForm;

@Component
public class CategoriaValidator {

  @Autowired
  private CategoriaRepository repository;

  public ValidationResult validar(CategoriaForm nova) {

    var result = ValidationResult.novo();

    var existeCategoriaCadastrada = repository.existsByNome(nova.nome());

    if (existeCategoriaCadastrada) {
      result.add(new CampoInvalido(
          "nome",
          "Já existe uma categoria cadastrada com esse nome."));
    }

    return result;
  }

}
