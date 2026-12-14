package io.github.dp.planeja.common.validation;

import java.util.ArrayList;
import java.util.List;

public class ValidationResult {

  private List<CampoInvalido> campoInvalidos;

  private ValidationResult(List<CampoInvalido> campoInvalidos) {
    this.campoInvalidos = campoInvalidos;
  }

  public static ValidationResult novo() {
    return new ValidationResult(new ArrayList<>());
  }

  //metodo que adiciona um campo invalido na lista de campos invalidos
  //parametros vem do record, tem q informar o nome e o erro daquela validacao do respectivo campo
  public void add(CampoInvalido campoInvalido) {
    this.campoInvalidos.add(campoInvalido);
  }

  public List<CampoInvalido> getCampoInvalidos() {
    return campoInvalidos;
  }

  //se os campos invalidos estiverem vazios, então o resultado é valido
  public boolean isInvalido() {
    return !campoInvalidos.isEmpty();
  }
}
