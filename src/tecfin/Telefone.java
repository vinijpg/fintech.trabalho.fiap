package tecfin;

public class Telefone {
    private int idTelefone;
    private String ddi;
    private String ddd;
    private String numero;
    private TipoTelefone tipo;

    public Telefone() { }

    public Telefone(String ddi, String ddd, String numero, TipoTelefone tipo) {
        this.ddi = ddi;
        this.ddd = ddd;
        this.numero = numero;
        this.tipo = tipo;
    }

    public void exibirTelefone() {
        System.out.println("br.com.fiap.fintech.model.Telefone: " + ddi + " (" + ddd + ") " + numero);
    }
}
