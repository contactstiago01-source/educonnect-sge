# EduConnect | Sistema de Gestão Educacional

[![Java 21](https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk)](https://www.java.com/)
[![Maven](https://img.shields.io/badge/Maven-build-C71A36?logo=apachemaven)](https://maven.apache.org/)
[![JUnit 5](https://img.shields.io/badge/JUnit-5-25A162?logo=junit5)](https://junit.org/junit5)

**Categoria:** Projeto acadêmico  
**Área:** Análise e Desenvolvimento de Sistemas | Programação Orientada a Objetos

Sistema de Gestão Educacional desenvolvido para aplicar fundamentos de orientação a objetos em um cenário acadêmico: cadastro de pessoas e cursos, organização de turmas, avaliações, autenticação e relatórios.

## Ambiente de testes no navegador

**[Acessar a interface web](https://contactstiago01-source.github.io/educonnect-sge/)**

A interface permite explorar fluxos relacionados às sete fases do trabalho. Ela é uma implementação independente em HTML, CSS e JavaScript e utiliza `localStorage` do navegador.

> **Importante:** GitHub Pages não executa Java. A interface web não substitui a aplicação Java. A implementação Java e seus testes automatizados estão no código-fonte deste repositório.

## Funcionalidades da aplicação Java

- Modelagem de alunos, professores e cursos.
- Criação de turmas e gerenciamento de alunos matriculados.
- Registro e validação de avaliações com notas de 0 a 10.
- Especialização de cursos presenciais e EAD por herança.
- Contratos de autenticação, abstração e perfis de usuário.
- Relatórios com uso de polimorfismo.
- Organização em camadas e testes automatizados.
- Validação de matrícula: 4 a 10 números ou formato acadêmico com hífen.

## Tecnologias

- Java 21
- Maven
- JUnit 5
- GitHub Actions
- HTML, CSS e JavaScript na interface web complementar

## Organização do código

```text
educonnect-sge/
├── .github/workflows/   # Integração contínua e publicação
├── docs/                # Roteiros e documentação
├── src/
│   ├── main/java/       # Código-fonte da aplicação
│   └── test/java/       # Testes automatizados
├── pom.xml
└── README.md
```

A estrutura detalhada das classes está organizada nos pacotes `model`, `repository`, `service` e `ui`.

## Executar localmente

Requisitos: JDK 21 e Maven instalados e configurados.

```bash
mvn clean verify
mvn exec:java
```

O workflow **Java CI** executa a verificação e os testes em alterações na branch principal e em pull requests.

## Documentação da atividade

Consulte o [roteiro de testes e evidências das fases](docs/roteiro-de-testes-mapa.md).

## Limitações conhecidas

A aplicação Java utiliza armazenamento em memória nesta etapa. A interface web complementar salva os dados somente no navegador atual. Não há banco de dados remoto nem autenticação de produção.

As credenciais e os dados de exemplo são exclusivamente didáticos.

---

Projeto acadêmico de **Tiago Caetano Melo** — Análise e Desenvolvimento de Sistemas.
