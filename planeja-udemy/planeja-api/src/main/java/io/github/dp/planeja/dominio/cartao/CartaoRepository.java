package io.github.dp.planeja.dominio.cartao;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import io.github.dp.planeja.dominio.cartao.model.CartaoEntity;

//ja menciona no repository que o tipo do id é UUID, assim o jpa sabe que o id é do tipo uuid e nao precisa converter para string
public interface CartaoRepository extends JpaRepository<CartaoEntity, UUID> {
  //metodo do jpa repository que busca um cartao pelo nome, retorna um optional, que pode ou nao ter o cartao
  Optional<CartaoEntity> findByNome(String nome);
}
