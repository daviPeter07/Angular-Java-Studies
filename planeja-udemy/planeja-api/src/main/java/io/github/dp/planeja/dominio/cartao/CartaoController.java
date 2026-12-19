package io.github.dp.planeja.dominio.cartao;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.github.dp.planeja.dominio.cartao.dto.CartaoDetalhes;
import io.github.dp.planeja.dominio.cartao.dto.CartaoForm;
import jakarta.validation.Valid;

@RestController
@RequestMapping("cartoes")
@CrossOrigin("*") //permite que qualquer origem acesse a api, para fins de teste
public class CartaoController {

  @Autowired
  private CartaoService service;

  @PostMapping
  //@Valid - valida o formulario de acordo com as anotações do CartaoForm, se nao for valido, retorna 400
  public ResponseEntity<CartaoDetalhes> criar(@RequestBody @Valid CartaoForm novo) {
    CartaoDetalhes detalhes = service.criar(novo);
    return ResponseEntity.status(HttpStatus.CREATED).body(detalhes); //201, criado com sucesso
  }

  @GetMapping("{id}")
  //se o parametro citado nao tiver o nome de id, o spring nao vai conseguir mapear o parametro da url para o metodo
  //mas o pathvariable consegue mapear o parametro da url para o metodo, mesmo que o nome do parametro seja diferente com um @PathVariable("id") UUID id
  public ResponseEntity<CartaoDetalhes> obterDetalhes(@PathVariable("id") UUID id) {
    var result = service.obterDetalhes(id);
    return ResponseEntity.ok(result); //200, ok
  }

  @PutMapping("{id}")
  public ResponseEntity<Void> atualizar(@PathVariable("id") UUID id, @RequestBody CartaoForm dadosAtualizacao) {
    service.atualizar(id, dadosAtualizacao);
    return ResponseEntity.noContent().build(); //204, sem conteudo
  }

  @GetMapping
  public Page<CartaoDetalhes> listar(
      @RequestParam(value = "page", defaultValue = "0") int page,
      @RequestParam(value = "size", defaultValue = "10") int size
  ) {
    var pageRequest = PageRequest.of(page, size);
    return service.listar(pageRequest);
  }

  @PatchMapping("{id}/status")
  public ResponseEntity<Void> mudarStatus(@PathVariable UUID id) {
    service.mudarStatus(id);
    return ResponseEntity.noContent().build(); //204, sem conteudo
  }
}
