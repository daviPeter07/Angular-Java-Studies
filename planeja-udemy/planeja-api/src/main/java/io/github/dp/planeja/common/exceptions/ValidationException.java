package io.github.dp.planeja.common.exceptions;

import java.util.List;

import io.github.dp.planeja.common.validation.CampoInvalido;

public class ValidationException extends RuntimeException {
  private final List<CampoInvalido> camposInvalidos;

  public ValidationException(List<CampoInvalido> camposInvalidos) {
    super("Erro de validação");
    this.camposInvalidos = camposInvalidos;
  }

  public List<CampoInvalido> getCamposInvalidos() {
    return camposInvalidos;
  }
}
