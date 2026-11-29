# Java Repetition Structures

Projeto desenvolvido como atividade prática do curso de Desenvolvimento Back-end, com foco na utilização de estruturas de repetição e controle de fluxo em Java.

## Objetivo

Praticar a utilização dos laços `while` e `do-while`, combinando estruturas de repetição, condições e entrada de dados pelo console.

## Funcionalidades

### Multiplication Table

- Recebe um número inteiro informado pelo usuário.
- Calcula a tabuada do número de 1 a 10.
- Utiliza o laço de repetição `while`.
- Exibe os resultados no console.

### Interactive Menu

- Apresenta um menu interativo com duas opções.
- Permite inserir e exibir palavras ou frases.
- Utiliza o laço de repetição `do-while`.
- Repete o menu até que o usuário escolha sair.
- Exibe uma mensagem de despedida ao encerrar.

## Tecnologias utilizadas

- Java
- IntelliJ IDEA
- Git
- GitHub

## Conceitos aplicados

- Estruturas de repetição `while` e `do-while`.
- Estruturas condicionais `if` e `else if`.
- Entrada de dados com a classe `Scanner`.
- Operadores aritméticos e relacionais.
- Variáveis e tipos de dados.
- Controle de fluxo.

## Estrutura do projeto

```text
java-repetition-structures/
├── src/
│   ├── MultiplicationTable.java
│   └── InteractiveMenu.java
├── .gitignore
└── README.md
```

## Como executar o projeto

### Pré-requisitos

- Java JDK instalado.
- IntelliJ IDEA ou outro ambiente compatível com Java.
- Git instalado (opcional).

### Executando pelo IntelliJ IDEA

1. Clone ou baixe este repositório.
2. Abra o projeto no IntelliJ IDEA.
3. Acesse a pasta `src`.
4. Abra o arquivo `MultiplicationTable.java` ou `InteractiveMenu.java`.
5. Execute o método `main`.
6. Interaja com o programa pelo console.

### Executando pelo terminal

Na raiz do projeto, compile os arquivos:

```bash
javac -encoding UTF-8 -d out src/MultiplicationTable.java src/InteractiveMenu.java
```

Para executar o programa de tabuada:

```bash
java -cp out MultiplicationTable
```

Para executar o menu interativo:

```bash
java -cp out InteractiveMenu
```

## Aprendizados

O desenvolvimento deste projeto permitiu compreender as diferenças entre os laços `while` e `do-while`, além de praticar a construção de menus interativos, a manipulação de entradas do usuário e o controle das condições de encerramento de um programa.

## Autor

André Franco da Rocha
