package io.github.dp.planeja.dominio.cartao;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import io.github.dp.planeja.dominio.cartao.model.CartaoEntity;

//ja menciona no repository que o tipo do id é UUID, assim o jpa sabe que o id é do tipo uuid e nao precisa converter para string
public interface CartaoRepository extends JpaRepository<CartaoEntity, UUID> {
  // metodo do jpa repository que busca um cartao pelo nome, retorna um optional,
  // que pode ou nao ter o cartao
  Optional<CartaoEntity> findByNome(String nome);

  @Query("""
      select c_
      from CartaoEntity c_
      where ( :id is null or c_.id != :id )
          and c_.nome = :nome
      """)
  List<CartaoEntity> findByNomeAndNotId(@Param("nome") String nome, @Param("id") UUID id);
}
