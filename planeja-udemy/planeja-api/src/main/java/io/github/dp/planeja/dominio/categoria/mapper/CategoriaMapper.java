package io.github.dp.planeja.dominio.categoria.mapper;

import org.mapstruct.Mapper;

import io.github.dp.planeja.dominio.categoria.dto.CategoriaDetalhes;
import io.github.dp.planeja.dominio.categoria.dto.CategoriaForm;
import io.github.dp.planeja.dominio.categoria.model.CategoriaEntity;

@Mapper(componentModel = "spring")
public interface CategoriaMapper {

  CategoriaEntity toEntity(CategoriaForm novo);

  CategoriaDetalhes toDetalhes(CategoriaEntity entity);

}
