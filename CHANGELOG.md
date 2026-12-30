# Changelog

Histórico do curso **sistema-biblioteca-com-IA**.
Tudo o que foi pedido, decidido e feito entra aqui.

Formato de data: **DD/MM/YYYY**.

Regra do repositório público: HTML, README e este changelog não levam caminho local, usuário da máquina, versão pontual do JDK instalado nem detalhe do sistema operacional. Isso fica só na conversa de desenvolvimento.

---

## 30/12/2026 — Aula 3 fechada (Módulo 2, Aula 1)

### Situação
- Aula 3 concluída no estudo: mapa da integração de LLM, sem código Java.
- É a Aula 1 do Módulo 2. A tag desta aula é `aula-3`.
- O Módulo 2 continua aberto. A próxima aula começa o código.
- Commit, push e tag `aula-3` ficam com o aluno.

### Isso muda o jeito de criar o curso?
- Não. Fechar aula continua o mesmo: material conferido, changelog, Git na mão do aluno.

### Checklist da Aula 3

| Passo | O que era | Estado |
|------|-----------|--------|
| 1 | Ver onde estamos | feito no material |
| 2 | Nome: integração de LLM, e os dois sentidos de “IA embarcada” | feito no material |
| 3 | Separar API de livros e IA | feito no material |
| 4 | Termos: LLM, prompt, tool, RAG, Langfuse | feito no material |
| 5 | Mapa das libs | feito no material |
| 6 | Ordem: chamada, chat, tools. RAG e Langfuse depois | feito no material |
| 7 | O que fica para depois | feito no material |
| 8 | Provar com as próprias palavras | prova desta aula |
| 9 | Commit, push e tag `aula-3` | o aluno faz na mão |

### O que a Aula 3 entregou
- HTML do mapa: `etapas do aprendizado/modulos/modulo-02-integracao-de-llm/index.html`.
- Nome do módulo: integração de LLM. “IA embarcada” ficou como termo de pesquisa.
- Destino escrito: chat na aplicação e alguns métodos de livro como tools.
- Ordem: BOM + starter, `ChatClient` e rota, HTML mínimo, tools. RAG e Langfuse depois.
- Prova da primeira resposta: curl ou Insomnia. Chat: HTML mínimo, depois que a rota responde.
- Projeto Java intacto. Sem Spring AI no `pom.xml`. Sem chave no Git.

### Etapas a mais que entraram nesta aula

Estas coisas não estavam no primeiro rascunho. Entraram no caminho, porque o estudo pediu.

#### 1. Mapa das libs antes do código
- O aluno pediu a geralzona: o que entra, para que serve, e a ordem do que já dá para ver funcionar.

#### 2. Nome pesquisável
- “IA embarcada” abriu o estudo. O nome que ficou é integração de LLM.

#### 3. Destino sem pular o básico
- Chat e tools ficam no mapa. O primeiro passo continua sendo o modelo devolver texto.

#### 4. Ferramenta de prova
- curl ou Insomnia mostram o HTTP. HTML mínimo entra quando o objetivo for o chat.

### Estado atual
- A API de livros do Módulo 1 continua no ar, como na tag `aula-2`.
- A Aula 3 é só o mapa. Git da aula ainda não foi feito.
- Próxima aula: BOM + starter do Google AI Studio.

### Próximo passo
- Aluno: commit, push e tag `aula-3`.
- Depois: Módulo 2, Aula 2, com código.

---

## 30/12/2026 — Prova: curl, Insomnia e HTML mínimo

### Pedido
- Saber se o chat ganha um HTML mínimo.
- Ou se a prova fica no terminal ou no Insomnia.
- Escolher o caminho melhor para ver e entender a fundo.

### Isso muda o jeito de criar o curso?
- Sim. A ferramenta de prova combina com o que a aula quer mostrar.

### Decisões
- Primeira resposta do modelo: curl ou Insomnia.
- Chat: HTML mínimo, depois que a rota já responde.
- O HTML não substitui a primeira prova.
- Ainda não há front pronto. Esta aula continua sendo o mapa.

### Feito
- A Aula 1 do Módulo 2 ganhou o quadro de como provar.
- Regras guardaram o momento.

---

## 30/12/2026 — Destino: chat e tools. Antes, o básico

### Pedido
- No fim, tools. Talvez Langfuse depois.
- No começo, definir alguns métodos como tools e chamar por um chat na aplicação.
- Saber se havia algo mais básico antes disso.

### Isso muda o jeito de criar o curso?
- Sim. O destino do aluno não vira o primeiro passo. Antes, entra o básico que faz a peça seguinte funcionar.

### Decisões
- Destino: chat na aplicação e alguns métodos de livro como tools.
- Antes: BOM, starter, `ChatClient` e uma resposta de texto.
- Depois do chat: tools.
- RAG e Langfuse ficam mais pra frente.
- Tool chama método. RAG busca texto. Não são a mesma peça.

### Feito
- A Aula 1 do Módulo 2 ganhou a ordem nova.
- README e regras guardaram o momento.

---

## 30/12/2026 — Regras: o momento do nome, não só a palavra

### Pedido
- Se a IA entendesse o porquê do pedido, a dúvida, a ajuda e o que mudou depois, tirar insight para as regras.
- O arquivo de regras é vivo. Guarda ideia e momento. Não só troca escrita.

### Isso muda o jeito de criar o curso?
- Sim. A regra passa a guardar o momento da dúvida, não só o texto final.

### O insight
- O aluno não pediu só um nome novo.
- A dúvida era: esse nome é meu, ou o mercado usa? A busca vai achar o assunto certo?
- A ajuda separou nome do estudo e nome aceito.
- A troca para integração de LLM foi a decisão. A regra precisa guardar o porquê.

### Feito
- `REGRAS_CRIACAO_DE_CURSO.md` ganhou o momento “IA embarcada” e as regras de nome pesquisável.
- Os fechamentos anteriores tinham tratado a conversa como troca de palavra. Este registro corrige isso.

---

## 30/12/2026 — Nome do Módulo 2: integração de LLM

### Pedido
- Trocar o nome “IA embarcada” para integração de LLM.

### Isso muda o jeito de criar o curso?
- Não. É o nome deste módulo. O método continua o mesmo.

### Decisões
- O Módulo 2 passa a se chamar integração de LLM.
- A pasta virou `modulo-02-integracao-de-llm`.
- “IA embarcada” fica só como termo de pesquisa, no sentido de IA no aparelho.

### Feito
- Aula, README, regras e links da Aula 2 atualizados.

---

## 30/12/2026 — Termo: IA embarcada e integração de LLM

### Pedido
- Saber se “IA embarcada” é termo do aluno ou do mercado.
- Saber quais termos são mais aceitos.

### Isso muda o jeito de criar o curso?
- Não. Dúvida de conteúdo vira explicação na aula.

### Decisões
- O nome “IA embarcada” veio do estudo do aluno. O mercado também usa.
- Em português, o sentido mais comum é IA no aparelho: chip, sensor, carro.
- Neste curso, o trabalho é integração de LLM no serviço Spring.
- A pasta do módulo, naquele momento, ainda era `modulo-02-ia-embarcada`. O nome foi trocado depois.

### Feito
- A Aula 1 do Módulo 2 passou a explicar os dois sentidos e os termos mais aceitos.

---

## 30/12/2026 — Módulo 2, Aula 1: mapa das libs de IA

### Pedido
- Mostrar o que vai precisar adicionar: libs e imports.
- Dizer, por cima, para que cada peça serve.
- Uma geralzona primeiro.
- Depois entrar mais fundo, uma coisa por vez.
- O que já der para colocar e ver funcionar, a gente faz.

### Isso muda o jeito de criar o curso?
- Sim. Antes de entrar fundo no código, a aula mostra o mapa das peças: o que já existe, o que entra, para que serve, e a ordem do que já dá para ver funcionar.
- A regra entrou em `REGRAS_CRIACAO_DE_CURSO.md`.

### Decisões
- Spring AI **2.1.1**, porque combina com Spring Boot 4.2.1.
- Primeira chamada: `spring-ai-bom` + um starter de modelo + `ChatClient`.
- O starter escolhido é o do Google AI Studio: `spring-ai-starter-model-google-genai`.
- A chave fica fora do Git.
- RAG, vector store de verdade, memória e MCP ficam depois.
- Esta aula continua sem mexer no `pom.xml`. O código começa na próxima.

### Feito
- A Aula 1 do Módulo 2 ganhou o mapa das libs e a ordem.
- README e regras atualizados.

---

## 30/12/2026 — Módulo 2, Aula 1: conceito de IA embarcada

### Pedido
- Seguir para a próxima aula, depois da Aula 2.
- A próxima peça é o Módulo 2: primeira aula de IA.
- Esta primeira aula é só o conceito. Sem código.

### Isso muda o jeito de criar o curso?
- Não. Continua um módulo por vez, aula em HTML, aluno na mão, Git na mão do aluno.
- A quebra maior da IA já estava nas regras. Esta aula só começa essa quebra.

### Decisões
- A terceira aula do curso é o Módulo 2, Aula 1.
- Tema: o que é IA embarcada neste sistema.
- Sem Java novo, sem dependência de IA, sem curl.
- A prova é explicar com as próprias palavras.
- A tag desta aula é `aula-3`, na ordem do curso.

### Feito
- Criada a pasta `etapas do aprendizado/modulos/modulo-02-ia-embarcada/`.
- Criado o HTML `index.html` dessa aula.
- README, regras e este changelog apontam para o Módulo 2.
- Git da Aula 2 já estava feito: commit `aula 2` e tag `aula-2`.

### Ainda na mão do aluno
- Estudar a aula de conceito.
- Commit, push e tag `aula-3`.

---

## 30/12/2026 — Módulo 1 fechado

### Situação
- Módulo 1 concluído no estudo: API de livros no ar, CRUD provado na mão.
- Aula 1: projeto Spring + H2.
- Aula 2: entidade, repository, service, controller, erros e prova com curl + H2.
- Commit, push e tag `aula-2` já foram feitos pelo aluno.
- IA, Flyway, MySQL, profiles, segurança e testes automáticos continuam para depois.

### Checklist da Aula 2

| Passo | O que era | Estado |
|------|-----------|--------|
| 1 | Na última aula... e o plano | feito |
| 2 | Termos, DDD e pastas `livro/` + `shared/` | feito |
| 3 | Entidade `Livro` e tabela no H2 | feito |
| 4 | Records de entrada e saída | feito |
| 5 | Repository | feito |
| 6 | Service e exceções | feito |
| 7 | Controller e handler de erro | feito |
| 8 | Prova com curl + H2 | feito |
| 9 | Commit, push e tag `aula-2` | feito pelo aluno |

### O que o Módulo 1 entregou
- Projeto Spring Boot em `projeto java/sistema-biblioteca-com-ia`.
- H2 em memória: `jdbc:h2:mem:biblioteca`, console em `/h2-console`.
- Pacotes por assunto: `livro/` e `shared/`.
- Entidade `Livro` e tabela `LIVRO`.
- API em `/api/livros`: cadastrar, listar, buscar, atualizar e apagar.
- Validação de entrada e erros JSON: `400`, `404`, `409`.
- Prova na mão, sem teste automático nesta aula.

### Prova que passou
- `POST /api/livros` → `201` e JSON com `id`.
- `GET /api/livros` e `GET /api/livros/1` → `200`.
- `PUT /api/livros/1` → `200`, ano atualizado.
- `GET /api/livros/999` → `404`.
- `POST` com título vazio → `400`.
- `POST` com ISBN repetido → `409`.
- `DELETE /api/livros/1` → `204`.
- No H2, `SELECT * FROM LIVRO` voltou sem linhas depois do delete.

### Etapas a mais que entraram neste módulo

Estas coisas não estavam no primeiro rascunho. Entraram no caminho, porque o estudo pediu.

#### 1. Aula 2 com termos e DDD
- Entraram `package-by-layer`, `package-by-feature` e DDD.
- O curso ficou em package-by-feature.
- Package-by-layer continua válido. Só não é o desenho deste curso.

#### 2. Toda aula seguinte começa com “Na última aula...”
- Resumo curto e falado do que já foi feito.

#### 3. Sem empréstimo neste projeto
- Domínio atual: livro.
- Mais pra frente, se o curso pedir: bibliotecário e leitor.

#### 4. Cada passo pede uma ação
- Transição, **Faça isso agora** e check que cobra só o que o passo pediu.

#### 5. Regras para criação de um curso
- Criado `REGRAS_CRIACAO_DE_CURSO.md`.
- Fechamento de módulo no changelog, como neste texto.

#### 6. Dúvidas que viraram explicação
- Injeção pelo construtor, não `@Autowired` no campo.
- `final` no repository: cuidado, não lei. A aula usa `final`.
- Interface `JpaRepository` não precisa de `@Repository`. O Spring Data acha sozinho.
- `@NotBlank` é para texto. `ano` é `Integer` e usa `@NotNull`.
- `@NotBlank` em `Integer` derruba o POST com 500.

#### 7. O que ficou só na conversa
- Ajuste de IDE, source root, corretor e atalho.
- Isso não entra no HTML público.

### Estado atual
- A API de livros responde.
- H2 em memória zera quando a aplicação para.
- Git da Aula 2 feito: commit `aula 2` e tag `aula-2` na `main`.

### Próximo passo
- Módulos de IA, bem quebrados.
- Flyway, MySQL, profiles, segurança e testes automáticos: mais pra frente.

---

## 30/12/2026 — Regras para criação de um curso

### Pedido
- Criar um arquivo de regras para criação de um curso.
- Revisar o que já foi pedido sobre o desenvolvimento do curso, não sobre código.
- Esse documento vai sendo alimentado e deve servir para cursos futuros.
- Sempre que surgir um pedido, pensar antes se isso mexe nas regras de como criar um bom curso.
- Começar pelo começo: repositório, pastas, módulos, aulas e como a dificuldade foi separada.
- Quando finalizar um módulo, changelog bem descrito, como no fechamento da Aula 1.
- Git o aluno faz. A IA só manda os comandos.
- Revisar se ficou dado pessoal nos arquivos públicos.

### Feito
- Criado `REGRAS_CRIACAO_DE_CURSO.md` na raiz.
- README passou a apontar para esse arquivo.
- Revisão dos arquivos públicos: sem caminho local, usuário da máquina ou detalhe do sistema.
- Comandos das aulas continuam genéricos: `java -version`, `mvn spring-boot:run`.

### Ainda alinhável depois
- A Aula 1 nasceu antes das regras novas de **Faça isso agora**. Pode ser alinhada mais pra frente, se o curso pedir.

---

## 30/12/2026 — Aula 2: cada passo pede uma ação

### Pedido
- Como é curso, cada etapa deve ligar no que já foi feito: agora que isso ficou claro, vamos para X.
- O check do fim só pode cobrar o que o passo pediu para fazer.
- O passo 2 mostrava as pastas, mas não mandava criar. O check cobrava mesmo assim.

### Feito
- Aula 2 ganhou, em cada passo, um bloco de transição e um bloco **Faça isso agora**.
- O passo 2 agora manda criar as pastas `livro` e `shared`, e só depois o check.
- Entrou também a explicação curta de ISBN, porque esse nome aparece na entidade.

---

## 30/12/2026 — Domínio do curso: sem empréstimo

### Pedido
- Empréstimo não é deste projeto.
- Mais pra frente podemos ter bibliotecário e leitor.

### Feito
- Aula 2 e README tiraram empréstimo dos exemplos.
- Os assuntos citados agora são livro, bibliotecário, leitor e IA.

---

## 30/12/2026 — Toda aula começa com “Na última aula...”

### Pedido
- Sempre começar a aula com um resumo bem rápido da aula anterior.
- Tom falado, tipo: na última aula iniciamos o projeto Spring, adicionamos as dependências, rodamos, e tal.

### Feito
- Aula 2 ganhou o bloco **Na última aula...**.
- README passou a registrar essa regra para as próximas aulas.

---

## 30/12/2026 — Aula 2 criada: termos, DDD e API de livros

### Pedido
- Seguir para a Aula 2.
- Sem teste automático: o objetivo agora é a API na mão.
- Anotar os termos `package-by-layer` e `package-by-feature`, para pesquisar depois.
- Explicar DDD: significado, uso prático e quando começou.
- Escolher o desenho de pacotes que fizer mais sentido.

### Decisões
- Sem TDD e sem teste automático na Aula 2. A prova é curl + H2 Console.
- Pacotes: **package-by-feature**. Pasta `livro/` e `shared/`.
- Motivo: o sistema ainda vai crescer com IA. Livro fica junto.
- Package-by-layer **não morreu**. Continua válido. Só não é o desenho deste curso.
- DDD leve: nome do negócio, pasta por assunto, regra no service.
- Records para entrada e saída. Entidade não sai no JSON.
- Código Java o aluno escreve na mão. A aula HTML ensina.

### Feito
- Criada a Aula 2: `etapas do aprendizado/modulos/modulo-01-sistema-biblioteca/aula-02.html`.
- Aula 1, README e este changelog apontam para a Aula 2.
- Aula 1 (commit, push e tag `aula-1`) já foi feita pelo aluno.

### Ainda na mão do aluno
- Escrever as classes da Aula 2.
- Provar o CRUD.
- Commit, push e tag `aula-2`.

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

- Commit, push e tag `aula-3` (o aluno faz na mão).
- Módulo 2, Aula 2: BOM + starter do Google AI Studio, e o código da primeira chamada.
- Chat HTML, tools, RAG e Langfuse: depois da primeira resposta.
- Flyway, MySQL, profiles, segurança e testes automáticos: mais pra frente.
