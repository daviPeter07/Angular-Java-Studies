package io.github.dp.planeja.dominio.cartao.dto;

import io.github.dp.planeja.dominio.cartao.model.BandeiraCartao;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

// Data Acess Object (DTO) - objeto de transferencia de dados
//apenas os dados que vao ser preenchidos no formulario
public record CartaoForm(
  //NotBlank - nao pode ser nulo ou vazio
    @NotBlank(message = "Campo obrigatório") 
    String nome,
        
    @NotNull(message = "Campo obrigatório")
    BandeiraCartao bandeira) {
}
