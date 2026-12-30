# sistema-biblioteca-com-IA

Sistema biblioteca com IA — curso feito na mão, um módulo por vez.

Tudo fica neste repositório e vai para o GitHub. A aula e o código Java ficam em pastas separadas.

## Estrutura

```
sistema-biblioteca-com-IA/
├── CHANGELOG.md
├── REGRAS_CRIACAO_DE_CURSO.md
├── etapas do aprendizado/
│   └── modulos/
│       ├── modulo-01-sistema-biblioteca/   ← aulas em HTML
│       │   ├── index.html                  ← Aula 1
│       │   └── aula-02.html                ← Aula 2
│       └── modulo-02-integracao-de-llm/
│           └── index.html                  ← Módulo 2, Aula 1
└── projeto java/
    └── sistema-biblioteca-com-ia/          ← projeto Spring Boot
```

## Como estudar

1. Abra o HTML da aula no navegador.
2. Toda aula, menos a primeira, começa com **Na última aula...**: um resumo rápido, falado, do que já foi feito.
3. Cada passo diz o que já ficou pronto, o que vem agora e o **Faça isso agora**.
4. Siga os passos na ordem.
5. Rode o Spring de dentro de `projeto java/sistema-biblioteca-com-ia`.
6. Só avance quando o checklist da aula estiver completo.
7. O histórico do que já foi feito fica no [CHANGELOG.md](CHANGELOG.md).
8. O código atual fica na `main`. Cada aula fechada ganha uma tag: `aula-1`, `aula-2`, e assim por diante.
9. As regras de como este curso é criado ficam em [REGRAS_CRIACAO_DE_CURSO.md](REGRAS_CRIACAO_DE_CURSO.md).

## Módulos

| Módulo | Tema | Estado |
|--------|------|--------|
| 1 | API completa: cadastro de livros, CRUD e APIs | Fechado. [Aula 1 — projeto Spring + H2](etapas%20do%20aprendizado/modulos/modulo-01-sistema-biblioteca/index.html) · [Aula 2 — Livro e API CRUD](etapas%20do%20aprendizado/modulos/modulo-01-sistema-biblioteca/aula-02.html) |
| 2 | Integração de LLM no serviço da biblioteca | Aula 1 fechada no estudo. [Aula 1 — integração de LLM](etapas%20do%20aprendizado/modulos/modulo-02-integracao-de-llm/index.html). Git e tag `aula-3` na mão do aluno. |

O Módulo 1 é a API completa, separado em aulas. A Aula 1 cobre Java 25, Initializr, o projeto em `projeto java` e o H2 com Hibernate `ddl-auto`. A Aula 2 fecha entidade, CRUD e a prova na mão com curl e H2. A API de livros já foi provada.

O Módulo 2 é a integração de LLM, bem quebrada. A Aula 1 é o mapa: o nome, quais libs entram, para que cada uma serve, e a ordem do que já dá para ver funcionar. Sem código Java ainda. A tag desta aula é `aula-3`. A próxima aula começa o código: BOM, starter do Google AI Studio e a primeira chamada.

## Decisões do curso

- Java **25** (LTS). O curso fica nesta versão.
- Usar **records** e os recursos atuais da linguagem, com explicação nas aulas.
- Essas explicações entram nos próximos módulos, quando forem escritos.
- Básico de Spring/CRUD não vira vários módulos. A quebra maior fica para a parte de IA.
- Git: trabalho na `main`. No fim de cada aula, tag (`aula-1`, `aula-2`). Sem branch longa por aula.
- Pacotes: **package-by-feature**. Livro fica em `livro/`. O modelo antigo, **package-by-layer**, continua válido; só não é o deste curso.
- Assuntos possíveis mais pra frente: livro, bibliotecário e leitor. Empréstimo não faz parte deste projeto.
- Aula 2 sem teste automático. A prova é curl + H2 Console.
- IA: Spring AI 2.1.1. Primeira chamada pelo Google AI Studio. A chave não entra no Git.
- Destino do Módulo 2: chat na aplicação e alguns métodos de livro como tools. Langfuse e RAG ficam depois.
- Antes das tools: a aplicação precisa chamar o modelo e devolver texto.
- Prova da primeira resposta: curl ou Insomnia. Chat: HTML mínimo, depois que a rota já responde.
