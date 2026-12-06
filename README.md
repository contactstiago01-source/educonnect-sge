# EduConnect — Sistema de Gestão Educacional (SGE)

**Projeto acadêmico — Programação Orientada a Objetos em Java**

Aplicação Java de console desenvolvida para praticar classes e objetos, associações, encapsulamento, herança, polimorfismo, interfaces, abstração e organização em camadas.

## Ambiente web para demonstração e testes

A interface web funcional está publicada em **GitHub Pages**:

https://contactstiago01-source.github.io/educonnect-sge/

Ela permite testar no navegador os fluxos das sete fases: cadastros de alunos, professores e cursos; turmas e matrículas; avaliações com validação de notas; modalidades presencial/EAD; autenticação demonstrativa; relatórios; e visualização da arquitetura.

**Limite técnico:** a interface web é uma implementação independente em HTML, CSS e JavaScript, com dados persistidos somente no localStorage do navegador. GitHub Pages não executa o programa Java nem fornece banco de dados compartilhado ou autenticação segura. O código Java abaixo continua sendo a aplicação principal da atividade e deve ser avaliado pelo repositório e pelo pipeline de testes.

## Tecnologias Java
- Java 21
- Maven
- JUnit 5
- GitHub Actions

## Arquitetura
- `model`: entidades acadêmicas e contratos
- `repository`: armazenamento temporário em memória
- `service`: regras de negócio
- `ui`: menu interativo por terminal

## Funcionalidades Java
- Cadastro de alunos, professores e cursos presenciais/EAD
- Criação de turmas, matrícula e remoção de alunos
- Validação de matrícula com 4 a 10 números ou formato acadêmico com hífen (ex.: 25116821-5), duplicidade e compatibilidade entre curso e turma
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

## Executar aplicação Java
Requer JDK 21 e Maven:

```bash
mvn clean verify
mvn exec:java
```

O workflow **Java CI** executa compilação e testes automaticamente em cada push e pull request para `main`. A publicação web é executada pelo workflow **Deploy EduConnect Test Page**.

## Dados e segurança
O repositório público não contém a matrícula acadêmica real do estudante. Os dados de exemplo são fictícios. A credencial administrativa no código Java e as credenciais de demonstração do site são exclusivamente didáticas e não devem ser usadas em sistemas reais.

## Escopo da entrega
A aplicação Java utiliza listas em memória e perde os dados ao encerrar o programa. A interface web utiliza localStorage e mantém os dados apenas no navegador atual. Nenhuma das duas versões usa banco de dados remoto nesta etapa.

---
Desenvolvido por **Tiago Caetano Melo** — Análise e Desenvolvimento de Sistemas.
