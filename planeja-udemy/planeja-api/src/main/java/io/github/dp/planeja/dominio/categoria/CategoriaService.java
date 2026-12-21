package io.github.dp.planeja.dominio.categoria;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import io.github.dp.planeja.dominio.categoria.dto.CategoriaDetalhes;
import io.github.dp.planeja.dominio.categoria.dto.CategoriaForm;

@Service
public class CategoriaService {

  public CategoriaDetalhes criar(CategoriaForm novo) {
    return null;
  }

  public Page<CategoriaDetalhes> listar(PageRequest pageRequest) {
    return null;
  }

  public void mudarStatus(UUID id) {
  }

}
