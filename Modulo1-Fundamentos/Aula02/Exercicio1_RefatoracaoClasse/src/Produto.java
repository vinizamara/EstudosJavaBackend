public class Produto {
    // Declaração de atributos
    private int codIdentificacao;
    private String nome;
    private double preco;
    private int quantidadeEstoque;

    // Método construtor
    public Produto(int codIdentificacao, String nome, double preco, int quantidadeEstoque) {
        if (preco > 0 && quantidadeEstoque >= 1) {
            this.codIdentificacao = codIdentificacao;
            this.nome = nome;
            this.preco = preco;
            this.quantidadeEstoque = quantidadeEstoque;
        } else {
            System.out.println("Produto não criado. O preço deve ser maior que zero e o estoque deve ser válido.");
        }
    }

    // Pega o valor de um atributo private
    public int getCodIdentificacao() {
        return codIdentificacao;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    // Método para exibir informações
    public void exibirInformacoes() {
        System.out.println("====== Informações do Produto: ======");
        System.out.println("Código de Identificação: " + codIdentificacao);
        System.out.println("Nome: " + nome);
        System.out.println("Preço: " + preco);
        System.out.println("Quantidade no Estoque: " + quantidadeEstoque);
    }

    public void alterarNome(String nome) {
        if (nome != null && !nome.isBlank()) {
            this.nome = nome;
            System.out.println("Nome do produto alterado para: " + nome);
        } else {
            System.out.println("Não foi possível alterar o nome. O nome informado é inválido.");
        }
    }

    public void aplicarDesconto(double desconto) {
        if (desconto > 0 && desconto <= 100) {
            preco -= preco * (desconto / 100);
            System.out.println("Desconto aplicado. Novo preço: " + preco);
        } else {
            System.out.println("Não foi possível aplicar o desconto. O valor deve estar entre 0 e 100%.");
        }
    }

    public void aplicarAumento(double aumento) {
        if (aumento > 0) {
            preco *= ((aumento + 100) / 100);
            System.out.println("Aumento aplicado. Novo preço: " + preco);
        } else {
            System.out.println("Não foi possível aplicar o aumento. O valor deve ser maior que zero.");
        }
    }

    public void adicionarEstoque(int quantidade) {
        if (quantidade > 0) {
            quantidadeEstoque += quantidade;
            System.out.println("Estoque atualizado. Quantidade atual: " + quantidadeEstoque);
        } else {
            System.out.println("Não foi possível adicionar ao estoque. A quantidade deve ser maior que zero.");
        }
    }

    public void removerEstoque(int quantidade) {
        if (quantidade > 0 && quantidade <= quantidadeEstoque) {
            quantidadeEstoque -= quantidade;
            System.out.println("Estoque atualizado. Quantidade atual: " + quantidadeEstoque);
        } else if (quantidade <= 0) {
            System.out.println("Não foi possível remover do estoque. A quantidade deve ser maior que zero.");
        } else {
            System.out.println("Não foi possível remover do estoque. A quantidade solicitada é maior que o estoque disponível.");
        }
    }
}
