# Roteiro de execução e evidências — MAPA EduConnect

**Estudante:** Tiago Caetano Melo  
**Disciplina:** Imersão Profissional Aplicando Orientação a Objetos  
**Projeto:** Sistema de Gestão Educacional (SGE)  
**Tecnologia:** Java 21 + Maven

> O R.A. deve ser preenchido somente no template individual da faculdade. Ele não foi incluído neste repositório público.

## 1. Preparar a execução

1. Abra o repositório no GitHub: https://github.com/contactstiago01-source/educonnect-sge
2. Baixe o projeto em **Code → Download ZIP** e extraia a pasta.
3. Abra a pasta extraída no VS Code.
4. Confirme que o JDK 21 e o Maven estão disponíveis no terminal:
   `java -version`  
   `mvn -version`
5. No terminal integrado do VS Code, dentro da pasta que contém `pom.xml`, execute:

```bash
mvn clean verify
```

O comando compila o projeto e executa os testes automatizados. Para abrir o menu interativo:

```bash
mvn exec:java
```

## 2. Roteiro dos prints por fase

Faça uma captura de tela real do VS Code mostrando o terminal e o resultado de cada etapa. No Windows, use **Win + Shift + S**. Salve os arquivos com os nomes sugeridos abaixo. Não use imagens ilustrativas como se fossem execução.

### Print 01 — Fase 1: Classes e objetos

No menu, cadastre um curso, um professor e um aluno, nesta ordem:

- Opção 1: curso presencial ou EAD.
- Opção 2: professor.
- Opção 3: aluno, informando o código do curso criado.

A matrícula aceita de 4 a 10 números ou o formato acadêmico com hífen `12345678-9` (exemplo: `25116821-5`). Teste também uma matrícula com 3 dígitos e outra com 11 dígitos: ambas devem ser rejeitadas. A captura deve mostrar as mensagens `[OK]` de cadastro. O código-fonte correspondente está em `model/Aluno.java`, `model/Professor.java` e `model/Curso.java`.

Nome sugerido: `01-fase-1-classes-objetos.png`.

### Print 02 — Fase 2: Associações e relacionamentos

Com os cadastros anteriores:

- Opção 4: crie uma turma com código, registro do professor e código do curso.
- Opção 5: matricule o aluno na turma.
- Opção 8: gere os relatórios para conferir os registros.

Nome sugerido: `02-fase-2-turmas-relacionamentos.png`.

### Print 03 — Fase 3: Encapsulamento e avaliações

- Opção 7: registre uma avaliação para o aluno matriculado, com nota válida (por exemplo, 8,5).
- Repita a opção 7 com nota 11 para comprovar a validação de erro.

A captura deve mostrar o registro válido e a mensagem de erro para a nota fora do intervalo de 0 a 10.

Nome sugerido: `03-fase-3-avaliacoes-validacao.png`.

### Print 04 — Fase 4: Herança e polimorfismo

- Opção 1: cadastre um curso presencial (informe P e uma sala).
- Opção 1 novamente: cadastre um curso EAD (informe E e uma plataforma).
- Opção 8: gere os relatórios dos cursos.

Os tipos concretos estão em `model/CursoPresencial.java` e `model/CursoEAD.java`.

Nome sugerido: `04-fase-4-heranca-polimorfismo.png`.

### Print 05 — Fase 5: Interface e abstração

A classe abstrata `Usuario` concentra os dados comuns; `Aluno`, `Professor` e `Administrador` implementam autenticação pelo contrato `Autenticacao`. Ao iniciar o programa, a mensagem de autenticação administrativa de exemplo aparece no terminal. Os testes automatizados também verificam a autenticação do aluno.

Nome sugerido: `05-fase-5-autenticacao-abstracao.png`.

### Print 06 — Fase 6: Relatórios e laços

- Cadastre ou carregue os dados.
- Use a opção 8 para percorrer e exibir os relatórios de alunos, professores e cursos.

Nome sugerido: `06-fase-6-relatorios.png`.

### Print 07 — Fase 7: Arquitetura em camadas

No VS Code, expanda `src/main/java/br/com/educonnect` e capture a estrutura contendo:

- `model`
- `service`
- `repository`
- `ui`
- `Main.java`

Nome sugerido: `07-fase-7-arquitetura.png`.

### Print 08 — Fase final: testes e consolidação

No terminal, execute novamente:

```bash
mvn clean verify
```

Capture a parte final do resultado com `BUILD SUCCESS` e os testes concluídos. O workflow **Java CI** também executa essa validação no GitHub a cada atualização do código.

Nome sugerido: `08-fase-final-testes.png`.

## 3. Dados fictícios para agilizar

No menu principal, a opção 9 carrega dados fictícios de teste (Ana Souza, Bruno Lima, professora Marina Lopes, cursos e turma de exemplo). Essa opção só funciona quando ainda não há cursos cadastrados. Use-a para demonstrar relatórios e avaliações sem digitar todos os registros novamente.

As listas são mantidas em memória: ao encerrar o programa, os registros criados durante aquela execução são perdidos. Isso é compatível com o armazenamento temporário solicitado na fase de arquitetura.

## 4. Organização das evidências no template

Insira os prints no quadro de respostas do template, em ordem, com uma legenda curta identificando a fase. Logo após cada print, cole o trecho de código da fase correspondente. Na fase 7, mostre a estrutura de pacotes; na fase final, mostre a execução dos testes.

Antes de enviar, confira se o nome e o R.A. estão corretos no template, se todas as imagens estão legíveis e se o arquivo final está salvo em PDF ou DOC.

## 5. Observação importante

O GitHub Actions já executou com sucesso o workflow **Java CI** e o workflow de publicação da página de testes no commit verificado antes da inclusão deste roteiro. Isso confirma a validação automatizada daquela versão, mas não substitui as capturas de tela locais de cada fase. Faça os prints somente depois de executar os passos acima.
