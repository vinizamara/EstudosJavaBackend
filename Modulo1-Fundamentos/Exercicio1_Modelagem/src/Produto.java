public class Produto {
    //Declaração de atributos
    private int codIdentificacao;
    private String nome;
    private double preco;
    private int quantidadeEstoque;

    // Método constructor
    public Produto (int codIdentificacao, String nome, double preco, int quantidadeEstoque){
        this.codIdentificacao = codIdentificacao;
        this.nome = nome;
        this.preco = preco;
        this.quantidadeEstoque = quantidadeEstoque;
    }

    // Pega o valor de um atributo private
    public int getCodIdentificacao(){
        return this.codIdentificacao;
    }

    // Altera o valor de um atributo private
    public void setCodIdentificacao(int codIdentificacao){
        this.codIdentificacao = codIdentificacao;
    }

    public String getNome(){
        return this.nome;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public double getPreco(){
        return this.preco;
    }

    public void setPreco(double preco){
        this.preco = preco;
    }

    public int getQuantidadeEstoque(){
        return this.quantidadeEstoque;
    }

    public void setQuantidadeEstoque(int quantidadeEstoque){
        this.quantidadeEstoque = quantidadeEstoque;
    }

    // Método para exibir informações
    public void exibirInformacoes() {
        System.out.println("Informações do Produto:");
        System.out.println("Código de Identificação: " + codIdentificacao);
        System.out.println("Nome: " + nome);
        System.out.println("Preço: " + preco);
        System.out.println("Quantidade no Estoque: " + quantidadeEstoque);
    }
}
