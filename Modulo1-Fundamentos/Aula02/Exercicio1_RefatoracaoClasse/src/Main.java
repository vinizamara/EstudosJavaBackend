/*
Exercício 1 — Refatoração da Classe Produto

Agora voltaremos ao projeto da aula anterior.

Contexto

A empresa percebeu que alguns funcionários estavam alterando informações dos produtos de maneira incorreta.

Sua missão é tornar a classe Produto mais segura.

Requisitos

Analise sua implementação atual e responda:

Parte A

Quais atributos realmente precisam possuir setter?

Justifique cada decisão.

Parte B

Quais atributos poderiam deixar de possuir setter?

Explique por quê.

Parte C

Remova os setters que considerar desnecessários.

Parte D

Substitua-os por métodos que representem ações do mundo real.

Exemplos:

alterarPreco()

adicionarEstoque()

removerEstoque()

Você pode escolher outros nomes, desde que façam sentido para o domínio do problema.

Parte E

Adicione validações simples.

Exemplos:

impedir preço negativo;
impedir adicionar quantidade negativa;
impedir remover mais produtos do que existem em estoque.

Você ainda não precisa utilizar exceções. Um if com uma mensagem no console é suficiente.
*/

public class Main {
    public static void main(String[] args) {

        // Criação dos produtos
        Produto produto1 = new Produto(1, "Copo", 10.00, 250);
        Produto produto2 = new Produto(2, "Paçoquinha", 10.00, 300);

        // Estado inicial
        System.out.println("\n--- Produtos cadastrados ---");
        produto1.exibirInformacoes();
        produto2.exibirInformacoes();


        // Teste de alteração de nome
        System.out.println("\n--- Teste alteração de nome ---");
        produto1.alterarNome("Copo de vidro");


        // Teste de nome inválido
        System.out.println("\n--- Teste nome inválido ---");
        produto1.alterarNome("");


        // Teste de aumento
        System.out.println("\n--- Teste aplicação de aumento ---");
        produto1.aplicarAumento(10);


        // Teste de aumento inválido
        System.out.println("\n--- Teste aumento inválido ---");
        produto1.aplicarAumento(-5);


        // Teste de desconto
        System.out.println("\n--- Teste aplicação de desconto ---");
        produto1.aplicarDesconto(20);


        // Teste de desconto inválido
        System.out.println("\n--- Teste desconto inválido ---");
        produto1.aplicarDesconto(150);


        // Teste de adicionar estoque
        System.out.println("\n--- Teste adicionar estoque ---");
        produto1.adicionarEstoque(100);


        // Teste de adicionar estoque inválido
        System.out.println("\n--- Teste adicionar estoque inválido ---");
        produto1.adicionarEstoque(-50);


        // Teste de remoção de estoque
        System.out.println("\n--- Teste remover estoque ---");
        produto1.removerEstoque(200);


        // Teste remoção maior que estoque disponível
        System.out.println("\n--- Teste remover estoque acima do disponível ---");
        produto1.removerEstoque(1000);


        // Estado final
        System.out.println("\n--- Estado final do produto ---");
        produto1.exibirInformacoes();
    }
}
