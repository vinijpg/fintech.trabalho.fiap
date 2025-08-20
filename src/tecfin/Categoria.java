package tecfin;

public class Categoria {
    private int idCategoria;
    private String nome;
    private String descricao;

    public Categoria() { }

    public Categoria(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }

    public void criarCategoria() {
        System.out.println("Criando categoria: " + nome + "\n" + descricao);
    }

    public void listarCategorias() {
        System.out.println("Listando categorias disponíveis...");
    }
}
