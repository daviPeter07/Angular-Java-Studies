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

@RestController
@RequestMapping("cartoes")
public class CartaoController {

  @Autowired
  private CartaoService service;

  @PostMapping
  public ResponseEntity<CartaoDetalhes> criar(@RequestBody CartaoForm novo) {
    CartaoDetalhes detalhes = service.criar(novo);
    return ResponseEntity.status(HttpStatus.CREATED).body(detalhes); //201, criado com sucesso
  }
}
