# Angular & Java Studies

Repositório onde registro meus estudos de **Angular** e **Java**. Aqui ficam listados os projetos, exercícios e anotações feitos ao longo do aprendizado, do front-end com Angular ao back-end com Java e Spring Boot.

O objetivo é consolidar o conhecimento por meio de prática e documentar a evolução dos estudos.

## Tecnologias

**Front-end**
- Angular
- TypeScript
- HTML5
- CSS3

**Back-end**
- Java
- Spring Boot (Web, Data JPA, Validation, Security)
- H2 Database
- Lombok e MapStruct
- Maven

## Estrutura do repositório

```text
Angular-Java-Studies/
├── README.md
├── angular-practice/        # Estudos de Angular
└── planeja-udemy/
    └── planeja-api/         # Estudos de Java + Spring Boot
```

## Projetos

### Angular

#### 01. Angular Practice

**Diretório:** [`angular-practice/`](./angular-practice/)

Aplicação para praticar os fundamentos do Angular: componentização, comunicação entre componentes, renderização condicional, eventos e estilização de interfaces.

**Conceitos abordados:**
- Componentes standalone
- Inputs e Outputs
- Event Binding
- Control Flow (`@if`, `@else` e `@for`)
- Estado e interatividade
- Integração com bibliotecas externas

A documentação detalhada está no [README do Angular Practice](./angular-practice/README.md).

### Java

#### 01. Planeja API

**Diretório:** [`planeja-udemy/planeja-api/`](./planeja-udemy/planeja-api/)

API REST em Java com Spring Boot, desenvolvida durante um curso da Udemy, para cadastro e gerenciamento de cartões.

**Conceitos abordados:**
- Criação de endpoints REST (`GET`, `POST`, `PUT`)
- Persistência com Spring Data JPA e banco H2
- DTOs e mapeamento com MapStruct
- Validação com Jakarta Bean Validation (`@NotBlank`, `@NotNull`)
- Regras de validação customizadas e consultas derivadas no repository
- Exceções customizadas e tratamento centralizado com `@RestControllerAdvice`
- Uso de `@Transactional` em atualizações

**Como rodar:**

```bash
cd planeja-udemy/planeja-api
./mvnw spring-boot:run
```

A API sobe na porta `8081` e o console do H2 fica em `/h2-console`.

## Referências

**Angular**
- [Angular — Documentação oficial](https://angular.dev/)
- [Angular Developer Roadmap](https://roadmap.sh/angular)
- [Angular — Tutorial interativo](https://angular.dev/tutorials/learn-angular)

**Java**
- [Spring Boot — Documentação oficial](https://docs.spring.io/spring-boot/)
- [Java Developer Roadmap](https://roadmap.sh/java)

## Organização dos estudos

Cada projeto tem seu próprio diretório e pode ter um README específico com os conceitos aplicados, as decisões de implementação e as instruções de execução.

Este repositório é atualizado conforme novos assuntos são estudados e novos projetos são desenvolvidos.
