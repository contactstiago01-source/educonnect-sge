# EduConnect — Sistema de Gestão Educacional (SGE)

**Projeto acadêmico — Programação Orientada a Objetos em Java**

Aplicação de console desenvolvida para praticar classes e objetos, associações, encapsulamento, herança, polimorfismo, interfaces, abstração e organização em camadas.

## Tecnologias
- Java 21
- Maven
- JUnit 5
- GitHub Actions

## Arquitetura
- `model`: entidades acadêmicas e contratos
- `repository`: armazenamento temporário em memória
- `service`: regras de negócio
- `ui`: menu interativo por terminal

## Funcionalidades
- Cadastro de alunos, professores e cursos presenciais/EAD
- Criação de turmas, matrícula e remoção de alunos
- Validação de duplicidade e compatibilidade entre curso e turma
- Registro de avaliações com notas de 0 a 10
- Autenticação por interface e perfis de usuário
- Relatórios polimórficos
- Dados fictícios para demonstração acadêmica
- Testes automatizados de regras principais

## Identificação acadêmica
- Estudante: Tiago Caetano Melo
- Disciplina: Imersão Profissional Aplicando Orientação a Objetos
- O R.A. é mantido somente no template privado de entrega, não no repositório público.

**Roteiro de execução e prints:** [docs/roteiro-de-testes-mapa.md](docs/roteiro-de-testes-mapa.md)

## Executar
Requer JDK 21 e Maven:

```bash
mvn clean verify
mvn exec:java
```

O workflow **Java CI** executa compilação e testes automaticamente em cada push e pull request para `main`.

## Dados e segurança
O repositório público não contém a matrícula acadêmica real do estudante. Os dados de exemplo são fictícios. A credencial administrativa apresentada no código existe exclusivamente para fins didáticos e não deve ser usada em sistemas reais.

## Escopo desta entrega
Esta versão utiliza listas em memória: os dados são perdidos ao encerrar o programa. Banco de dados, API e interface web não fazem parte desta etapa acadêmica.

---
Desenvolvido por **Tiago Caetano Melo** — Análise e Desenvolvimento de Sistemas.

<!-- CI valida compilação e testes em Java 21. -->
