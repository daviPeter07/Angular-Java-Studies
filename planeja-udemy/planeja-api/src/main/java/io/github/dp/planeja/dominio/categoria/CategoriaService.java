package io.github.dp.planeja.dominio.categoria;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import io.github.dp.planeja.common.exceptions.RegistroNaoEncontradoException;
import io.github.dp.planeja.common.exceptions.ValidationException;
import io.github.dp.planeja.common.validation.ValidationResult;
import io.github.dp.planeja.dominio.categoria.dto.CategoriaDetalhes;
import io.github.dp.planeja.dominio.categoria.dto.CategoriaForm;
import io.github.dp.planeja.dominio.categoria.mapper.CategoriaMapper;
import io.github.dp.planeja.dominio.categoria.model.CategoriaEntity;
import jakarta.transaction.Transactional;

@Service
public class CategoriaService {

  @Autowired
  private CategoriaValidator validator;
  @Autowired
  private CategoriaRepository repository;
  @Autowired
  private CategoriaMapper mapper;

  public CategoriaDetalhes criar(CategoriaForm novo) {
    ValidationResult result = validator.validar(novo);

    if (result.isInvalido()) {
      throw new ValidationException(result.getCampoInvalidos());
    }

    CategoriaEntity entity = mapper.toEntity(novo);

    repository.save(entity);

    return mapper.toDetalhes(entity);
  }

  public Page<CategoriaDetalhes> listar(PageRequest pageRequest) {
    return repository.findAll(pageRequest)
        .map(mapper::toDetalhes);
  }

  @Transactional
  public void mudarStatus(UUID id) {
    var categoria = repository.findById(id).orElseThrow(RegistroNaoEncontradoException::new);

    categoria.setAtivo(!categoria.getAtivo());
    
  }

}
