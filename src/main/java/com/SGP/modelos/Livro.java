package com.sgp.modelos;

public class Livro {
    
    private String nome;
    private String genero;  // Atributo privado, acessível somente dentro da classe Pessoa
    private double preco;  // Atributo privado, acessível somente dentro da classe Pessoa

    // Construtor que recebe nome, genero e preço como parâmetros

    public Livro(String nome, String genero, double preco) {
        this.nome = nome;
        this.genero = genero;
        this.preco = preco;
    }

    // Inicializa com valores padrão
    public Livro() {
        this.nome = "Se Não Fosse Você";
        this.preco = 49.99;
        this.genero = "Romance";
    }

    // Método específico que exibe informaçãoes de nome, genero e preço do livro
    public void informacoes() {
        System.out.println("Livro: " + nome+ ", Gênero: " + genero + ", Preço:" + preco);
    }

    // Métodos Getters e Setters para acesso controlado aos atributos privados
    
    //GET-Retorna os valores do atributo

    public String getNome() {
        return nome;
    }
    public String getGenero() {
        return genero;
    }
    public double getPreco(){
        return preco;
    }
    //SET-Define novos valores do atributo

    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setGenero(String genero) {
        this.genero = genero;
    }
    public void setPreco (double preco){
        this.preco = preco;
    }
    //toString
    @Override
    public String toString() {
        return "Livro [nome=" + nome + ", genero=" + genero + ", preco=" + preco + "]";
    }
}