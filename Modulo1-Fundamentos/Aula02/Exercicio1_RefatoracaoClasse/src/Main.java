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
    public static void main(String[] args){
        Produto produto1 = new Produto(1, "Copo", 10.00, 20);
        Produto produto2 = new Produto(2, "Paçoquinha", 10.00, 300);

        produto1.exibirInformacoes();
        produto2.exibirInformacoes();
    }
}
