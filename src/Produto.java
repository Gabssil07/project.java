public class Produto {
    public String nome;
    public int id;
    public String desc;

    // Construtor
    public Produto(String nome, int id, String desc) {
        this.nome = nome;
        this.id = id;
        this.desc = desc;
    }

    // Método para imprimir informações
    public void imprimir() {
        System.out.println("Produto Id: " + id + ", Nome: " + nome + ", Descrição: " + desc);
    }

    // Métodos para alterar nome e descrição
    public void mudarNome(String novoNome) { 
        this.nome = novoNome;
    }

    public void mudarDescricao(String novaDesc) {
        this.desc = novaDesc;
    }

    // Main
    public static void main(String[] args) {
        Produto p;

        // Instanciando objetos corretamente
        p = new Produto("Camiseta", 1, "Caneta azul esferográfica");
        p.imprimir();

        System.err.println("Mudança de nome");
        p.mudarNome("Camiseta Vermelha");
        p.imprimir();

        System.err.println("Mudança de descrição");
        p.mudarDescricao("Caneta vermelha com tinta permanente");
        p.imprimir();

        // Outro produto
        p = new Produto("Caderno", 2, "Caderno universitário 200 folhas");
        p.imprimir();
    }
}
