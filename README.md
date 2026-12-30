# sistema-biblioteca-com-IA

Sistema biblioteca com IA — curso feito na mão, um módulo por vez.

Tudo fica neste repositório e vai para o GitHub. A aula e o código Java ficam em pastas separadas.

## Estrutura

```
sistema-biblioteca-com-IA/
├── CHANGELOG.md
├── etapas do aprendizado/
│   └── modulos/
│       └── modulo-01-sistema-biblioteca/   ← aulas em HTML
└── projeto java/
    └── sistema-biblioteca-com-ia/          ← projeto Spring Boot
```

## Como estudar

1. Abra o HTML da aula no navegador.
2. Siga os passos na ordem.
3. Rode o Spring de dentro de `projeto java/sistema-biblioteca-com-ia`.
4. Só avance quando o checklist da aula estiver completo.
5. O histórico do que já foi feito fica no [CHANGELOG.md](CHANGELOG.md).
6. O código atual fica na `main`. Cada aula fechada ganha uma tag: `aula-1`, `aula-2`, e assim por diante.

## Módulos

| Módulo | Tema | Aula atual |
|--------|------|------------|
| 1 | API completa: cadastro de livros, CRUD e APIs | [Aula 1 — projeto Spring + H2](etapas%20do%20aprendizado/modulos/modulo-01-sistema-biblioteca/index.html) |

O Módulo 1 é a API completa, separado em aulas. A Aula 1 cobre Java 25, Initializr, o projeto em `projeto java` e o H2 com Hibernate `ddl-auto`. A Aula 2 fecha entidade, CRUD e testes. IA fica para os módulos seguintes.

## Decisões do curso

- Java **25** (LTS). O curso fica nesta versão.
- Usar **records** e os recursos atuais da linguagem, com explicação nas aulas.
- Essas explicações entram nos próximos módulos, quando forem escritos.
- Básico de Spring/CRUD não vira vários módulos. A quebra maior fica para a parte de IA.
- Git: trabalho na `main`. No fim de cada aula, tag (`aula-1`, `aula-2`). Sem branch longa por aula.
