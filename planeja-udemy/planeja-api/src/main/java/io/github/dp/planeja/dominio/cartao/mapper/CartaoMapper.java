package io.github.dp.planeja.dominio.cartao.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import io.github.dp.planeja.dominio.cartao.dto.CartaoDetalhes;
import io.github.dp.planeja.dominio.cartao.dto.CartaoForm;
import io.github.dp.planeja.dominio.cartao.model.CartaoEntity;

@Mapper(componentModel = "spring")
public interface CartaoMapper {
  CartaoEntity toEntity(CartaoForm form);

  CartaoDetalhes toDetalhes(CartaoEntity entity);

  void update(@MappingTarget CartaoEntity entity, CartaoForm dadosAtualizacao);
}
