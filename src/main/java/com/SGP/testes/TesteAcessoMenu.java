package com.sgp.testes;

import java.util.Scanner;
import com.sgp.modelos.Livro;
import com.sgp.util.Validacoes;

public class TesteAcessoMenu {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Livro livro = new Livro("Teste", "Suspense", 24.99);
        int opcao;

        do {
            imprimirMenu();
            opcao = recebeOp(scanner);

            switch (opcao) {
                case 1:
                    System.out.println(livro.toString());
                    break;
                case 2:
                    alterarNome(livro, scanner);
                    break;
                case 3:
                    alterarGenero(livro, scanner);
                    break;
                case 4:
                    alterarPreco(livro, scanner);
                    break;
                case 5:
                    livro.informacoes();
                    break;
                case 0:
                    System.out.println("Programa finalizado!");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        scanner.close();
    }

    public static void imprimirMenu() {
        System.out.println("\n=== Menu de Acesso ===");
        System.out.println("1. Mostrar informações do livro");
        System.out.println("2. Alterar nome");
        System.out.println("3. Alterar gênero");
        System.out.println("4. Alterar preço");
        System.out.println("5. Mostrar informações");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    public static int recebeOp(Scanner scanner){
        int opcao;
        try {
            opcao = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Por favor, digite um número válido!");
            opcao = -1;
        }
        return opcao;
    }

    public static void alterarNome(Livro livro, Scanner scanner) {
        System.out.print("Digite o novo nome: ");
        String novoNome = scanner.nextLine();
        if (Validacoes.nomeValido(novoNome)) {
            livro.setNome(novoNome);
            System.out.println("Nome alterado com sucesso!");
        } else {
            System.out.println(Validacoes.mensagemErroNome(novoNome));
        }
    }

    public static void alterarGenero(Livro livro, Scanner scanner) {
        System.out.print("Digite o novo gênero: ");
        String novoGenero = scanner.nextLine();
        if (!novoGenero.isEmpty()) { // validação simples
            livro.setGenero(novoGenero);
            System.out.println("Gênero alterado com sucesso!");
        } else {
            System.out.println("Gênero inválido!");
        }
    }

    public static void alterarPreco(Livro livro, Scanner scanner) {
        System.out.print("Digite o novo preço: ");
        try {
            double novoPreco = Double.parseDouble(scanner.nextLine());
            if (novoPreco >= 0) {
                livro.setPreco(novoPreco);
                System.out.println("Preço alterado com sucesso!");
            } else {
                System.out.println("Preço inválido! Deve ser maior ou igual a 0.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Erro: Por favor, digite um número válido!");
        }
    }
}
