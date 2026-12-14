package io.github.dp.planeja.dominio.cartao;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import io.github.dp.planeja.common.exceptions.RegistroNaoEncontradoException;
import io.github.dp.planeja.common.exceptions.ValidationException;
import io.github.dp.planeja.dominio.cartao.dto.CartaoDetalhes;
import io.github.dp.planeja.dominio.cartao.dto.CartaoForm;
import io.github.dp.planeja.dominio.cartao.mapper.CartaoMapper;
import io.github.dp.planeja.dominio.cartao.model.CartaoEntity;

@Service
public class CartaoService {

  @Autowired
  private CartaoValidator validator;
  @Autowired
  private CartaoRepository repository;
  @Autowired
  private CartaoMapper mapper;

  public CartaoDetalhes criar(CartaoForm form) {

    var result = validator.validar(form);

    if (result.isInvalido()) {
      throw new ValidationException(result.getCampoInvalidos());
    }
    CartaoEntity entity = mapper.toEntity(form);
    // CartaoEntity entity = new CartaoEntity();
    // entity.setBandeira(form.bandeira());
    // entity.setNome(form.nome());
    repository.save(entity);

    return mapper.toDetalhes(entity);
  }

  public CartaoDetalhes obterDetalhes(UUID id) {
    return repository
        .findById(id)
        .map(mapper::toDetalhes)
        // pode ser escrita assim
        // .map(entity -> mapper.toDetalhes(entity));
        .orElseThrow(() -> new RegistroNaoEncontradoException());
  }
}
