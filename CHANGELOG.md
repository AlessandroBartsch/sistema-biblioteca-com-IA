# Changelog

Histórico do curso **sistema-biblioteca-com-IA**.
Tudo o que foi pedido, decidido e feito entra aqui.

Formato de data: **DD/MM/YYYY**.

Regra do repositório público: HTML, README e este changelog não levam caminho local, usuário da máquina, versão pontual do JDK instalado nem detalhe do sistema operacional. Isso fica só na conversa de desenvolvimento.

---

## 30/12/2026 — Git do curso: `main` + tag por aula

### Pedido
- A ideia de branch por aula (`aula-1`, `aula-2`) foi descartada.
- Combinado: trabalho na `main`. No fim de cada aula, uma tag.

### Por que tag
- Quem clona pega sempre o código mais novo.
- A tag congela o retrato daquela aula.
- Dá para voltar e ver o projeto como estava no fim da Aula 1: `git checkout aula-1`.
- Branch longa por aula confunde: a pessoa clona a errada e fica no passado.

### Como fica
- Commit e push continuam na mão do aluno.
- Depois do push da `main`: `git tag aula-1` e `git push origin aula-1`.
- Aula 2 fecha com a tag `aula-2`.

### Feito
- Aula 1, README e este changelog passaram a registrar essa regra.
- A tag em si o aluno cria depois do commit.

---

## 30/12/2026 — Aula 1 fechada

### Situação
- Aula 1 concluída no estudo: projeto Spring de pé, H2 conectado e console aberto.
- Commit, push e tag `aula-1` ficam com o aluno. A aula pede para ele executar o Git na mão.
- Aula 2 ainda não começou: entidade `Livro`, CRUD e APIs.

### Checklist da Aula 1

| Passo | O que era | Estado |
|------|-----------|--------|
| 1 | Entender o projeto | feito |
| 2 | Pasta local + GitHub + clone | feito |
| 3 | Java 25 | feito |
| 4 | Spring Initializr | feito |
| 5 | Dependências | feito |
| 6 | Projeto em `projeto java/` | feito |
| 7 | Subir a aplicação e passar o teste | feito |
| 8 | H2 + `ddl-auto` | feito |
| 9 | Commit, push e tag `aula-1` | o aluno faz na mão |

### O que a Aula 1 entregou
- Repositório com aula HTML e projeto Spring em pastas separadas.
- Spring Boot 4.2.1, Java 25, Maven.
- Banco H2 em memória: `jdbc:h2:mem:biblioteca`.
- Console em `/h2-console`.
- Hibernate com `ddl-auto=update`.
- Aplicação web na porta 8080, com Tomcat embutido.
- `show tables` no console volta vazio. Isso é esperado: ainda não existe entidade `Livro`.

### Etapas a mais que entraram nesta aula

Estas coisas não estavam no primeiro rascunho da Aula 1. Entraram no caminho, porque o estudo pediu.

#### 1. Curso na mão, um módulo por vez
- Pedido: aprender Java/Spring e depois IA, fazendo o código na mão.
- Decisão: Módulo 1 = API completa da biblioteca, separada em aulas.
- Aula 1 ficou só com o nascimento do projeto + H2.
- CRUD e entidade ficaram para a Aula 2.
- IA fica para módulos seguintes, bem quebrada.

#### 2. Projeto Java separado da aula
- Pedido: o Spring fica em `projeto java/`.
- A aula HTML fica em `etapas do aprendizado/modulos/`.
- Os dois vão para o mesmo repositório GitHub.

#### 3. Java 25 e records
- O curso fechou em Java 25.
- Records e recursos atuais da linguagem entram quando o código Java começar a ser escrito.

#### 4. Dúvida de `mvnw` e `mvn spring-boot:run`
- `chmod +x mvnw` só entra se o wrapper não executar.
- `./mvnw -v` é só conferência.
- Com Maven instalado, `mvn spring-boot:run` basta.

#### 5. H2 no final da Aula 1
- Pedido: não deixar o banco para outra aula.
- Entrou o passo 8: `application.properties`, console e `ddl-auto`.
- Aviso: Flyway, MySQL e produção ficam para mais pra frente.

#### 6. Explicação de `validate` e `none`
- Pedido: o quadro do `ddl-auto` estava bom, mas produção precisava de mais contexto.
- Entrou a seção 8.3.1:
  - `validate` confere entidade e tabela; se não bater, a aplicação não sobe.
  - `none` não mexe no banco; script, DBA ou migration mandam no schema.
  - `update` continua sendo o valor do curso.

#### 7. Repositório público sem dado da máquina
- Pedido: HTML, README e changelog não levam caminho local nem detalhe do sistema.
- Isso ficou só na conversa de desenvolvimento.

#### 8. H2 configurado e teste passou
- `application.properties` recebeu URL, usuário, console, `ddl-auto=update` e `show-sql`.
- `mvn test` passou: 1 teste, 0 falhas.

#### 9. Aplicação subiu e ficou de pé
- Com Spring Web no `pom.xml`, o Tomcat subiu na porta 8080.
- Log confirmou: `H2 console available at '/h2-console'` e `Tomcat started on port 8080`.
- Console aberto com `jdbc:h2:mem:biblioteca`, usuário `sa`, senha vazia.
- `show tables` sem linhas: banco vivo, ainda sem tabela de livros.

### Estado atual do projeto Spring
- Pacote gerado: `com.alessandro.sistema_biblioteca_com_ia`
- Dependências no `pom.xml` neste fechamento:
  - `spring-boot-h2console`
  - `spring-boot-starter-data-jpa`
  - `spring-boot-starter-thymeleaf`
  - `spring-boot-starter-webmvc`
  - `spring-boot-starter-web`
  - `spring-boot-starter-validation`
  - `spring-boot-devtools`
  - `h2`
- Observação: a Aula 1 pedia Spring Web. No Boot 4 o nome atual é `spring-boot-starter-webmvc`. `spring-boot-starter-web` ainda existe, mas está depreciado.
- Observação: Thymeleaf veio na geração e não é necessário para a API.

### Próximo passo
- Aula 2: entidade `Livro`, repository, service, controller, testes e fechamento da API.

---

## 30/12/2026 — Aula 1: explicação de `validate` e `none`

### Pedido
- O quadro do `ddl-auto` ficou bom, mas `validate` e `none` precisavam de explicação melhor: o que são e por que entram em produção.

### Feito
- Aula 1 ganhou a seção 8.3.1, no mesmo formato de tabela, com o papel de `validate`, `none` e `update`.
- Entrou uma explicação curta de migration e Flyway, com aviso de que isso fica para mais pra frente.

---

## 30/12/2026 — Aula 1: H2 configurado e teste passou

### Feito
- `application.properties` recebeu URL do H2, console e `ddl-auto=update`.
- `mvn test` passou: 1 teste, 0 falhas.
- A aplicação de teste subiu com Spring Boot 4.2.1.

### Observação
- A linha `spring.h2.console.settings.web-allow-others=true` libera o console para acesso fora do localhost. No estudo local o padrão `false` basta.

---

## 30/12/2026 — Repositório público: sem dado local nos arquivos

### Pedido
- Não colocar no HTML, README ou arquivos que sobem ao GitHub nada do sistema operacional local.
- Caminhos e detalhes da máquina podem ir no chat.
- Revisão final pode existir depois, para não atrapalhar o desenvolvimento agora.

### Feito
- Aula 1, README e changelog limpos de caminho absoluto, pasta de usuário e comando específico do ambiente local.

---

## 30/12/2026 — Organização das pastas de estudo

### Pedido
- Criar na raiz a pasta `etapas do aprendizado`.
- Dentro dela, criar a pasta `modulos`.
- Mover `modulo-01-sistema-biblioteca` para `etapas do aprendizado/modulos/`.
- Criar um changelog na raiz e anotar tudo o que já foi descrito e feito até aqui.

### Feito
- Pasta criada: `etapas do aprendizado/modulos/`.
- Aula movida para: `etapas do aprendizado/modulos/modulo-01-sistema-biblioteca/index.html`.
- `README.md` e a Aula 1 atualizados com o novo caminho.
- Este `CHANGELOG.md` criado na raiz.

### Estrutura atual

```
sistema-biblioteca-com-IA/
├── CHANGELOG.md
├── README.md
├── LICENSE
├── .gitignore
├── etapas do aprendizado/
│   └── modulos/
│       └── modulo-01-sistema-biblioteca/
│           └── index.html
└── projeto java/
    ├── sistema-biblioteca-com-ia.zip
    └── sistema-biblioteca-com-ia/
        ├── pom.xml
        ├── mvnw
        └── src/
```

---

## 30/12/2026 — Aula 1 passa a incluir H2 e `ddl-auto`

### Pedido
- Colocar a configuração do H2 no final deste módulo/aula.
- Explicar Hibernate `ddl-auto` com clareza.
- Se algo ficar para depois, avisar que será visto mais pra frente.
- Não quebrar básico de Spring/CRUD em muitos módulos: isso já é conhecido.
- A quebra maior fica para a implementação de IA.
- Separar por aulas.
- Módulo 1 = API completa.
- Dentro do módulo existem aulas.
- Aula 1 ia do tópico 1 ao 8; agora inclui também o H2.

### Feito
- Aula 1 reorganizada: tópicos 1 a 9.
- Passo 8 novo: configurar H2 + Hibernate `ddl-auto`.
- Passo 9: commit e push.
- Explicados os valores de `ddl-auto`: `none`, `validate`, `update`, `create`, `create-drop`.
- Valor do curso: `update`.
- Aviso: tabela de livros só aparece na Aula 2, quando existir a entidade.
- Aviso: Flyway, MySQL, produção, segurança e IA ficam para mais pra frente.
- Aula 2 prevista: entidade `Livro`, repository, service, controller, testes e fechamento da API.

### Ainda pendente nesta aula
- `application.properties` do projeto ainda está só com `spring.application.name=sistema-biblioteca-com-ia`.
- A configuração do H2 ainda não foi gravada no arquivo. Isso é passo da Aula 1, feito na mão.
- Já existe pasta `target/` dentro do projeto Spring, sinal de que o Maven já compilou pelo menos uma vez.

---

## 30/12/2026 — Dúvida: `chmod`, `mvnw` e `mvn spring-boot:run`

### Pedido
- `chmod +x mvnw` precisa disso?
- `./mvnw -v` precisa?
- Não é só mandar `mvn spring-boot:run`?

### Resposta registrada
- `chmod +x mvnw` só entra se o wrapper não estiver executável.
- `./mvnw -v` é só conferência. Não sobe a aplicação.
- Com Maven instalado, `mvn spring-boot:run` basta.
- Comando correto: `mvn spring-boot:run` (hífen, sem espaço no `:`).
- Antes de subir, `java -version` precisa mostrar 25.
- A Aula 1 passou a mostrar `mvn spring-boot:run` como caminho simples.

---

## 30/12/2026 — Projeto Java em pasta separada

### Pedido
- O projeto Java fica em:
  `sistema-biblioteca-com-IA/projeto java`
- Tudo vai para o GitHub.
- O projeto fica separado da aula.

### Feito
- Pasta `projeto java` criada.
- Projeto Spring gerado e colocado em `projeto java/sistema-biblioteca-com-ia/`.
- Zip também ficou em `projeto java/sistema-biblioteca-com-ia.zip`.
- Aula e README passaram a apontar para essa pasta.
- Combinado: aula de um lado, código Spring do outro, os dois no mesmo repositório GitHub.

### O que o Initializr gerou neste momento
- Spring Boot **4.2.1**
- Java **25**
- Maven
- Pacote gerado: `com.alessandro.sistema_biblioteca_com_ia`
- Dependências no `pom.xml`:
  - `spring-boot-h2console`
  - `spring-boot-starter-data-jpa`
  - `spring-boot-starter-thymeleaf`
  - `spring-boot-starter-validation`
  - `spring-boot-devtools`
  - `h2`
- Observação: a Aula 1 pedia **Spring Web** para API REST. O projeto gerado veio com **Thymeleaf**.
- Observação: o pacote ficou com underline porque o package name automático não foi trocado para `com.alessandro.biblioteca`.

---

## 30/12/2026 — Decisão de Java 25 e records

### Pedido / decisão do curso
- O curso usa Java **25**.
- Usar **records** e recursos atuais da linguagem.
- Essas explicações entram nas aulas quando o código Java começar a ser escrito.

### Conferido para o curso
- Initializr oferece Java 17, 21, 25 e 27. Padrão do site: 17. Mais recente: 27.
- Spring Boot 4.2.1 pede Java 17 ou mais novo.
- O curso fica no Java 25.

---

## 30/12/2026 — Aula 1 em HTML (Módulo 1)

### Pedido original
- Criar um projeto Java com Spring para usar IA e aprender passo a passo.
- Primeiro: API com CRUD básico, banco H2, Hibernate e Spring, para subir local e testar.
- Fazer na mão, estilo curso.
- Primeira etapa = um módulo.
- Módulo 1: sistema biblioteca, cadastro de livros, CRUD e APIs.
- Dentro do módulo, criar um arquivo HTML que ensina a fazer isso.
- Por enquanto: pasta local, GitHub, clone.
- Depois: Spring Initializr, dependências, gerar o projeto e jogar no repo.
- Colocar isso no HTML, com a continuação para depois.

### Feito
- Criado o HTML da Aula 1.
- Caminho inicial: `modulo-01-sistema-biblioteca/index.html`.
- A aula ensina, na ordem:
  1. Entender o projeto
  2. Pasta local + GitHub + clone
  3. Trocar Java
  4. Spring Initializr
  5. Dependências
  6. Gerar e colocar no repositório
  7. Conferir e subir
  8. Commit e push (depois o H2 entrou antes do Git)
- Continuação prevista na época: entidade, H2, Hibernate, repository, service, controller, testes.
- Aula aberta e conferida no navegador.

### Dependências combinadas para o Módulo 1
- Spring Web
- Spring Data JPA
- H2 Database
- Validation
- Spring Boot DevTools
- Lombok ficou de fora no começo, para ver getter/setter na mão.

### Initializr combinado
- Site: https://start.spring.io
- Project: Maven
- Language: Java
- Spring Boot: 4.2.1 estável
- Group: `com.alessandro`
- Artifact: `sistema-biblioteca-com-ia`
- Package sugerido na aula: `com.alessandro.biblioteca`
- Packaging: Jar
- Java: primeiro a aula falou 17; depois o curso fechou em **25**

---

## 30/12/2026 — Começo do repositório

### Pedido / feito pelo aluno
- Criou uma pasta local.
- Criou o repositório no GitHub.
- Fez o clone.

### Estado encontrado no início
- Repo: https://github.com/AlessandroBartsch/sistema-biblioteca-com-IA
- Remote: `git@github.com:AlessandroBartsch/sistema-biblioteca-com-IA.git`
- Branch: `main`
- Commit inicial: `b1b14ea Initial commit`
- Arquivos iniciais: `README.md`, `LICENSE`, `.gitignore`
- Ainda não havia projeto Spring nem aula HTML.

### Objetivo geral do projeto
- Sistema de biblioteca com IA.
- Aprender a implementar IA em cima de um serviço Java/Spring.
- Primeiro a API da biblioteca. Depois a IA.

---

## Ainda não feito

- Commit, push e tag `aula-1` (o aluno faz na mão).
- Aula 2: entidade `Livro`, CRUD e APIs.
- Módulos de IA.
- Flyway, MySQL, profiles e segurança: mais pra frente.
