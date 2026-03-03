package com.sgp.testes; // Declaração do pacote

import com.sgp.modelos.Livro;

public class Teste { // Definição da classe Teste

    public static void main(String[] args) {
        // Testando o método com um livro não inicializado
        Livro livroNulo = null;
        imprimirLivro(livroNulo);

        // Testando o método com um Livro inicializado
        Livro livroPadrao = new Livro("A Empregada", "Romance", 20.0);
        imprimirLivro(livroPadrao);

        // Testando o construtor com valores padrão
        Livro livro = new Livro();
        System.out.println("\nTestando construtor com valores padrão:");
        imprimirLivro(livro);

        // Acesso ao método público
        livro.informacoes();

        // Acessando o atributo através do getter público
        System.out.println("Nome (getter): " + livro.getNome());

        // Modificando o atributo privado através do setter
        livro.setNome("Verity");
        System.out.println("Nome modificado (setter): " + livro.getNome());

        // Modificando genero através do setter
        livro.setGenero("Romance");
        System.out.println("Livro após modificações: " + livro.toString());
    }

    // Método estático para imprimir informações de um livro
    public static void imprimirLivro(Livro livro) {
        if (livro == null) {
            System.out.println("Livro não inicializado!");
            return;
        }
        System.out.println(livro);
        livro.informacoes();
    }
}
