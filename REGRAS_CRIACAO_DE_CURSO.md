# Regras para criação de um curso

Este arquivo guarda **como criar um bom curso com IA**.
Não é regra de código. É regra de ensino, organização e material.

Ele nasceu no curso **sistema-biblioteca-com-IA** e deve servir para cursos futuros.

Sempre que surgir um pedido novo, a primeira pergunta é:

> Isso muda o jeito de criar o curso?

Se mudar, esta regra entra aqui. Depois o conteúdo já escrito é ajustado, se precisar.

---

## 1. Para que serve

- Ensinar passo a passo, na mão.
- Deixar o aluno saber o que vem pela frente.
- Guardar o que já foi aprendido, para não esquecer.
- Guardar o momento da dúvida: por que o aluno perguntou, e o que mudou depois.
- Separar aula, código e histórico.
- Poder reusar o método em outro curso.

---

## 2. Como este curso começou

1. O aluno criou a pasta local, o repositório no GitHub e o clone.
2. O objetivo ficou: primeiro uma API de biblioteca; depois IA em cima desse serviço.
3. O curso é **na mão**: a aula ensina, o aluno escreve o código.
4. A primeira entrega foi um HTML de aula, não o CRUD pronto.
5. O Módulo 1 virou a API completa, partida em aulas.
6. A Aula 1 nasceu o projeto Spring e configurou o H2.
7. A Aula 2 ensina entidade, CRUD e a prova na mão.
8. O Módulo 2 começa a integração de LLM. A primeira aula é o mapa, sem código. Essa aula é a terceira do curso. A tag é `aula-3`.

O básico que o aluno já conhece **não** vira vários módulos.
A quebra maior fica para a parte difícil, neste caso a IA.

---

## 3. Organização do repositório

Aula e código ficam separados. Os dois vão para o mesmo GitHub.

```
repositorio-do-curso/
├── README.md
├── CHANGELOG.md
├── REGRAS_CRIACAO_DE_CURSO.md
├── etapas do aprendizado/
│   └── modulos/
│       └── modulo-01-nome-do-modulo/
│           ├── index.html          ← Aula 1
│           └── aula-02.html        ← Aula 2
└── projeto java/
    └── nome-do-projeto/            ← código do aluno
```

| Pasta / arquivo | Para que serve |
|---|---|
| `etapas do aprendizado/modulos/` | Material de estudo, um módulo por pasta |
| `index.html` | Primeira aula do módulo |
| `aula-02.html`, `aula-03.html`... | Aulas seguintes |
| `projeto java/` | Projeto que o aluno constrói |
| `README.md` | Como estudar e decisões atuais |
| `CHANGELOG.md` | Tudo o que foi pedido, decidido e feito |
| `REGRAS_CRIACAO_DE_CURSO.md` | Como criar o curso |

Regra: não misturar `pom.xml` com o HTML da aula.

---

## 4. Módulo, aula e dificuldade

| Peça | O que é | Exemplo neste curso |
|---|---|---|
| Módulo | Um resultado completo | Módulo 1 = API de livros |
| Aula | Um pedaço estudável do módulo | Aula 1 = projeto + H2 |
| Passo | Uma ação pequena dentro da aula | Criar a pasta `livro` |

Como separar:

- Um módulo entrega uma coisa que funciona.
- Dentro do módulo, as aulas seguem a ordem natural do trabalho.
- Não quebrar o básico em dezenas de módulos.
- O que for difícil, novo ou longo ganha módulo próprio e aulas menores.
- O que ficar para depois precisa estar escrito: “vamos ver mais pra frente”.

Neste curso:

- Módulo 1, Aula 1: nascer o Spring e ligar o H2.
- Módulo 1, Aula 2: livro, CRUD e prova na mão.
- Módulo 2, Aula 1: integração de LLM, mapa das libs e ordem. Sem código. Tag `aula-3`.
- Aulas seguintes do Módulo 2: IA, bem quebrada.
- Assuntos possíveis depois: bibliotecário e leitor.
- Empréstimo **não** faz parte deste projeto.

---

## 5. Como escrever uma aula

### 5.1 Abertura

- Título claro.
- TL;DR de 1 ou 2 linhas.
- Plano completo, numerado, antes de começar.
- Toda aula, menos a primeira, começa com **Na última aula...**
- Esse resumo é falado e curto, tipo: “a gente criou o projeto, colocou as dependências, rodou, e tal”.

### 5.2 Cada passo

Todo passo precisa ter:

1. **Agora que...** — o que já ficou pronto
2. **Faça isso agora** — a ação daquele passo
3. Explicação curta, tabela ou código
4. Check que cobra **só** o que o passo pediu

Errado: mostrar um desenho e, no fim, cobrar “criei as pastas” sem ter mandado criar.

Certo: mandar criar as pastas, dizer o caminho, e só então o check.

### 5.3 Linguagem

- Português.
- Frase curta.
- Termo novo ganha nome, significado e, se ajudar, quando surgiu.
- Termo técnico fica anotado para pesquisar depois.
- O nome que o aluno trouxe pode abrir o estudo. Não precisa ser o nome final.
- Se o termo tiver dois sentidos, a aula mostra os dois e diz qual este curso usa.
- O nome do módulo precisa ser pesquisável. Se a busca cair em outro assunto, o nome está ruim.
- Não dizer que um modelo “morreu” se ele só deixou de ser o escolhido.
- Explicar o porquê, não só o comando.

### 5.4 Visual

- HTML da aula, no navegador.
- Emoji com função, não enfeite solto.
- Tabela quando houver comparação.
- Bloco pequeno. Sem textão.
- Checklist e barra de progresso.

### 5.5 Código no curso

- O aluno escreve na mão.
- A aula mostra o arquivo, o caminho e o código.
- Sem Lombok no começo, se o objetivo for ver a classe de verdade.
- Records entram quando o JSON aparecer, com explicação.
- Teste automático só entra se o objetivo daquela etapa for teste.
- Se o objetivo for a API, a prova pode ser curl + console do banco.
- A ferramenta de prova combina com o que a aula quer mostrar.
- Terminal ou Insomnia mostram o pedido e a resposta HTTP.
- HTML mínimo entra quando o objetivo for a tela, como um chat.
- A tela não substitui a primeira prova da rota.

---

## 6. O que explicar e o que adiar

Entra na aula quando o aluno vai usar agora.

Fica para depois, com aviso escrito:

- produção
- migration / Flyway
- troca de banco
- segurança
- profiles
- IA, se o módulo atual ainda é a API

Quando um valor de estudo for diferente de produção, explicar os dois.
Exemplo: no curso usamos `ddl-auto=update`; em produção o comum é `validate` ou `none`.

---

## 7. Repositório público

HTML, README, changelog e este arquivo **não** levam:

- caminho absoluto da máquina
- nome de usuário do sistema
- pasta pessoal
- versão pontual do JDK instalado na máquina
- comando específico de um gerenciador local

Isso pode existir só na conversa de desenvolvimento.

Comando da aula fica genérico:

- `java -version`
- `mvn spring-boot:run`
- `cd "projeto java/nome-do-projeto"`

O GitHub do curso e o pacote Java do projeto podem aparecer, porque fazem parte do material.

---

## 8. Changelog

O `CHANGELOG.md` registra pedido, decisão e o que foi feito.

Quando **finalizar um módulo**, o changelog ganha um fechamento bem descrito, no estilo da Aula 1:

- situação
- checklist
- o que o módulo entregou
- etapas a mais que entraram no caminho
- estado atual
- próximo passo

Data no formato **DD/MM/YYYY**.

---

## 9. Git

- A IA **não** faz commit, push, tag nem branch, salvo pedido explícito.
- Quando o aluno for fazer, a IA só manda os comandos.
- Trabalho na `main`.
- No fim de cada aula, uma tag: `aula-1`, `aula-2`.
- Sem branch longa por aula.
- Tag não é branch. `git checkout aula-1` entra em detached HEAD; isso é normal. Depois volta com `git checkout main`.

---

## 10. Papel da IA neste repositório

1. Ler este arquivo antes de mudar aula, README ou changelog.
2. Em todo pedido, perguntar se isso vira regra de curso.
3. Se o pedido parecer só uma troca de palavra, procurar a dúvida por trás.
4. Se virar regra, atualizar este arquivo com a ideia e o momento, não só o texto novo.
5. Ajustar o conteúdo já escrito quando a regra nova pedir.
6. Não inventar módulo, assunto ou prova que o aluno não pediu.
7. Não colocar dado pessoal no material público.
8. Não fazer Git no lugar do aluno.

---

## 11. Regras já aprendidas neste curso

Estas regras saíram do próprio desenvolvimento. Ficam aqui para o próximo curso.

1. Curso na mão: a aula ensina, o aluno faz.
2. Um módulo por vez.
3. Módulo = resultado completo. Aula = pedaço do módulo.
4. Básico conhecido não vira vários módulos.
5. Dificuldade maior ganha quebra maior.
6. Aula em HTML, com plano completo no topo.
7. Aula seguinte começa com **Na última aula...**
8. Cada passo tem transição, **Faça isso agora** e check honesto.
9. Termo novo fica anotado para pesquisar depois.
10. Dúvida do aluno vira explicação na aula, se for conteúdo.
11. Antes de entrar fundo no código, a aula mostra o mapa das peças: o que já existe, o que entra, para que serve, e a ordem do que já dá para ver funcionar.
12. Falha pontual do aluno **não** vira regra da aula, se ele pedir para não colocar.
13. Repositório público sem dado da máquina.
14. Changelog vivo, e fechamento descrito no fim do módulo.
15. Git na mão do aluno. Tag por aula. Sem branch longa.
16. Prova da etapa combina com o objetivo: se não for teste, não empurrar TDD.
17. Domínio do projeto manda nos exemplos. Não inventar assunto de outro sistema.
18. O nome que o aluno usou no começo é ponto de partida. Não é sentença.
19. Termo com dois sentidos entra na aula com os dois sentidos.
20. Nome de módulo precisa levar a uma busca útil.
21. Troca de nome não é só reescrever a palavra. Atualiza aula, pasta, README, links e deixa o nome antigo como termo de pesquisa.
22. Este arquivo guarda o momento: a dúvida, o porquê, a ajuda e a decisão.
23. O destino do aluno não vira o primeiro passo. Antes, entra o básico que faz a peça seguinte funcionar.
24. Prova da rota: curl ou Insomnia. Prova do chat: HTML mínimo, depois que a rota já responde.

---

## 12. Como alimentar este arquivo

Quando o aluno pedir melhoria de ensino, organização, linguagem ou material:

1. Entender a dúvida, não só a frase.
2. Atualizar esta regra com a ideia e o momento.
3. Atualizar a aula ou o README, se o conteúdo atual ficou velho.
4. Registrar no changelog.

Este documento cresce junto com o curso.
Não precisa nascer completo. Precisa ficar verdadeiro.
Não é só um lugar para trocar palavra. É o caderno do método.

---

## 13. Momento: o nome “IA embarcada”

Este bloco guarda um momento do curso, para o próximo curso não repetir só a troca da palavra.

### O que o aluno pediu
- Saber se “IA embarcada” era termo dele ou do mercado.
- Saber quais nomes são mais aceitos.
- Depois, mudar o módulo para integração de LLM.
- Por fim, pediu que esta regra guardasse o insight, não só a palavra nova.

### A dúvida por trás
- O aluno não queria um apelido interno.
- Queria um nome que outra pessoa reconheça, e que uma busca ache o assunto certo.

### O que a ajuda fez
- Separou o nome do estudo e o nome do mercado.
- Mostrou que, em português, “IA embarcada” cai muito em chip, câmera e carro.
- Apontou o nome mais preciso para este trabalho: integração de LLM.
- O aluno decidiu o nome novo.

### O que mudou depois
- Módulo, pasta, aula, README e links passaram a dizer integração de LLM.
- “IA embarcada” ficou na aula como termo de pesquisa, com o outro sentido.

### A regra que ficou
- Nome inicial do aluno abre o estudo.
- Nome final precisa ser claro, aceito e pesquisável.
- Quando o nome muda, muda o material inteiro, e a regra guarda o porquê.

---

## 14. Momento: tools, chat e o básico antes

### O que o aluno pediu
- No fim, criar tools.
- Um chat dentro da aplicação, chamando essas tools.
- Langfuse mais pra frente.
- No começo, já definir alguns métodos como tools.
- Depois perguntou se havia algo mais básico antes.

### A dúvida por trás
- O aluno já via o destino.
- Queria saber se dava para começar pelo destino, ou se faltava uma base.

### O que a ajuda fez
- Separou destino e primeiro passo.
- Mostrou a ordem: chamada do modelo, chat, tools.
- Deixou RAG e Langfuse para depois.
- Explicou: tool é método que o modelo pede. Sem a chamada funcionando, não há a quem entregar a ferramenta.

### A regra que ficou
- Destino escrito no mapa, desde cedo.
- Primeiro passo = a peça mais básica que já dá para ver funcionar.
- Observação, como Langfuse, entra quando já existe chamada para observar.

---

## 15. Momento: terminal, Insomnia ou HTML

### O que o aluno pediu
- Saber se fazemos um HTML mínimo para o chat.
- Ou se a prova fica no terminal, no Insomnia, ou no front.
- Queria o caminho melhor para ver e entender a fundo.

### A dúvida por trás
- O chat é o destino visível.
- A dúvida era qual ferramenta ensina melhor, não qual é mais bonita.

### O que a ajuda fez
- Separou ver o HTTP e ver a conversa.
- curl e Insomnia mostram pedido, status e resposta.
- HTML mínimo mostra o uso do chat.
- A tela entra depois que a rota já responde.

### A regra que ficou
- Primeira prova da integração: curl ou Insomnia.
- Chat: HTML mínimo, só campo, botão e resposta.
- Cada ferramenta entra na aula em que ela ensina o ponto certo.
