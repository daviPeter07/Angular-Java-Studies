package io.github.dp.planeja.dominio.categoria;

import io.github.dp.planeja.dominio.categoria.model.CategoriaEntity;
import jakarta.validation.constraints.NotBlank;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<CategoriaEntity, UUID> {

  boolean existsByNome(String nome);

}
