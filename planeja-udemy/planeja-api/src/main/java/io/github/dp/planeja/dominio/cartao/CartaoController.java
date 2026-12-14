package io.github.dp.planeja.dominio.cartao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.github.dp.planeja.dominio.cartao.dto.CartaoDetalhes;
import io.github.dp.planeja.dominio.cartao.dto.CartaoForm;
import jakarta.validation.Valid;

@RestController
@RequestMapping("cartoes")
public class CartaoController {

  @Autowired
  private CartaoService service;

  @PostMapping
  //@Valid - valida o formulario de acordo com as anotações do CartaoForm, se nao for valido, retorna 400
  public ResponseEntity<CartaoDetalhes> criar(@RequestBody @Valid CartaoForm novo) {
    CartaoDetalhes detalhes = service.criar(novo);
    return ResponseEntity.status(HttpStatus.CREATED).body(detalhes); //201, criado com sucesso
  }
}
