package io.github.dp.planeja.dominio.cartao.model;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "cartao")
@Getter
@Setter
public class CartaoEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID) //gera o id automaticamente
  private UUID id;

  //@Column opcional, apenas se coluna tiver nome diferente
  @Column(name = "nome", nullable = false, length = 30) 
  private String nome;

  @Column(name = "bandeira")
  @Enumerated(EnumType.STRING) //string para os valores, caso seja ordinal vai ser os ids dos enums
  private BandeiraCartao bandeira;

  @Column(name = "data_cadastro")
  private LocalDateTime dataCadastro;

  @Column(name = "ativo")
  //Boolean para permitir null, caso seja boolean primitivo, nao permite null e o default é false
  private Boolean ativo = true;

  @PrePersist
  public void prePersist() {
    setDataCadastro(LocalDateTime.now());
  }
}