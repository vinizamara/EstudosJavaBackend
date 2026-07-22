/*
Exercício 1 — Modelagem
Contexto

Uma pequena loja deseja cadastrar os produtos que vende.

Para esta primeira versão do sistema, ela informou que cada produto deve possuir:

um código de identificação;
um nome;
um preço;
a quantidade disponível em estoque.

Sua tarefa é modelar a primeira versão da classe Produto.

Requisitos

Implemente uma classe Produto que contenha:

Os atributos necessários.
Um construtor para inicializar o objeto.
Métodos get e set apenas quando fizerem sentido.
Um método exibirInformacoes().
Uma classe Main que crie pelo menos dois produtos e exiba suas informações.
*/

public class Main {
    public static void main(String[] args){
        Produto produto1 = new Produto(1, "Copo", 10.00, 20);
        Produto produto2 = new Produto(2, "Paçoquinha", 10.00, 300);

        produto1.exibirInformacoes();
        produto2.exibirInformacoes();
    }
}
