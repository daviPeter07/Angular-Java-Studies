package io.github.dp.planeja.dominio.cartao;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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

    var result = validator.validar(form, null);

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

  // @Transactional - abre uma transacao e um EntityManager (contexto de persistencia do JPA) ao entrar no metodo.
  // O findById devolve uma entidade "gerenciada": o Hibernate guarda um snapshot do estado original dela.
  // Quando o metodo termina (commit), o Hibernate compara a entidade com o snapshot (dirty checking)
  // e, se algo mudou, gera sozinho o UPDATE (flush). Por isso nao precisa chamar repository.save().
  // No criar() o save e necessario porque a entidade e nova (o Hibernate ainda nao a conhece).
  // Sem o @Transactional a entidade ficaria "detached" apos o findById, a alteracao nao seria
  // gravada e o PUT retornaria 204 sem salvar nada (ai seria preciso chamar o save).
  // Se lancar uma RuntimeException (ex: ValidationException), a transacao sofre rollback.
  // So funciona quando o metodo e chamado de outra classe (via proxy do Spring) e se for public.
  @Transactional
  public void atualizar(UUID id, CartaoForm dadosAtualizacao) {
    // entidade gerenciada: qualquer alteracao feita nela dentro da transacao sera salva no commit
    var entity = repository.findById(id).orElseThrow(() -> new RegistroNaoEncontradoException());

    var result = validator.validar(dadosAtualizacao, id);

    if (result.isInvalido()) {
      throw new ValidationException(result.getCampoInvalidos());
    }

    // apenas altera os campos do objeto em memoria; o UPDATE no banco acontece no fim do metodo (commit)
    mapper.update(entity, dadosAtualizacao);
  }

  public Page<CartaoDetalhes> listar(PageRequest pageRequest) {
    return repository.findAll(pageRequest).map(mapper::toDetalhes);
  }

  @Transactional
  public void mudarStatus(UUID id) {
    //RegistroNaoEncontradoException e lancada se nao encontrar o cartao com o id informado, o new é chamado para criar a excecao
    var cartao = repository.findById(id).orElseThrow(RegistroNaoEncontradoException::new);
    cartao.setAtivo(!cartao.getAtivo()); //inverte o valor do ativo
  }
}
