package io.github.dp.planeja.dominio.categoria;

import io.github.dp.planeja.dominio.categoria.model.CategoriaEntity;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<CategoriaEntity, UUID> {

}
