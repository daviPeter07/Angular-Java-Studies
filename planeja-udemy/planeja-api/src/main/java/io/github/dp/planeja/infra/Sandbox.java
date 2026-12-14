package io.github.dp.planeja.infra;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import io.github.dp.planeja.dominio.cartao.CartaoRepository;
import io.github.dp.planeja.dominio.cartao.model.BandeiraCartao;
import io.github.dp.planeja.dominio.cartao.model.CartaoEntity;

//commandlinerunner serve para executar algo no momento que a aplicação sobe, mas não é recomendado usar em produção, apenas para testes, exige o metodo run
@Component //so pra ser scaneada
public class Sandbox implements CommandLineRunner {

  @Autowired
  private CartaoRepository cartaoRepository;

  public void salvarCartao() {
    CartaoEntity cartao = new CartaoEntity();
    cartao.setNome("Cartão de Teste");
    cartao.setBandeira(BandeiraCartao.MASTERCARD);

    //metodo save do jpa repository (interface do nosso repository), que salva no banco de dados
    cartaoRepository.save(cartao);
  }
   
  @Override
  public void run(String... args) throws Exception {
    //salvarCartao();
  }
}
