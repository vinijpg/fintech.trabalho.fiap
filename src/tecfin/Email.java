package tecfin;

public class Email {
    private int idEmail;
    private String email;
    private TipoEmail tipo;

    public Email() {}

    public Email(String email, TipoEmail tipo) {
        this.email = email;
        this.tipo = tipo;
    }
}
