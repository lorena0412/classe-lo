# Descrição

--------

Este projeto contém exemplos simples em Java que demonstram conceitos básicos de Programação Orientada a Objetos (POO): encapsulamento, construtores, getters/setters e validações.

--------

## Arquivos principais

- `src/main/java/com/sgp/modelos/Livro.java` — classe `Livro` com `nome`, `genero`, `preco`, construtores, `informacoes()`, getters, setters e `toString()`.
- `src/main/java/com/sgp/testes/Teste.java` — exemplo que cria objetos `Livro`, testa construtores e imprime resultados.
- `src/main/java/com/sgp/testes/TesteAcessoMenu.java` — menu de console para visualizar/alterar `Livro`.
- `src/main/java/com/sgp/util/Validacoes.java` — validações estáticas para nome, genero e preco, com mensagens de erro.

--------

## Principais pontos

-Validações de entrada: nome (não vazio, sem dígitos) e preço (não negativo).
- Menu interativo (`TesteAcessoMenu`) com opções para mostrar dados, alterar nome/genero/preco e exibir informações.
- Construtor padrão em `Livro` fornece valores de exemplo quando necessário.