package io.github.dp.planeja.dominio.categoria.dto;

import jakarta.validation.constraints.NotBlank;

public record CategoriaForm(
  //string nome, que nao pode ser nulo ou vazio, caso seja, retorna 400 com a mensagem "Campo obrigatório"
    @NotBlank(message = "Campo obrigatório") String nome) {

}
