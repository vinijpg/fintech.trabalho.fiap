package tecfin;

public class Telefone {
    private int idTelefone;
    private String ddi;
    private String ddd;
    private String numero;


    public Telefone() { }

    public Telefone(String ddi, String ddd, String numero) {
        this.ddi = ddi;
        this.ddd = ddd;
        this.numero = numero;

    }

    public void exibirTelefone() {
        System.out.println("br.com.fiap.fintech.model.Telefone: " + ddi + " (" + ddd + ") " + numero);
    }
}
