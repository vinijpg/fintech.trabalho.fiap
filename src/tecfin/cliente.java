package tecfin;

import java.time.LocalDate;
import java.util.List;

public class cliente {

    private int idUsuario;
    private String nome;
    private String sobrenome;
    private LocalDate dataNascimento;
    private String fotoPerfil;

    private List<Telefone> telefones;
    private List<Email> emails;
    private List<Transacao> transacoes;
    private List<MetaFinanceira> metas;

    public cliente() { }

    public cliente(int idUsuario, String nome, String sobrenome, LocalDate dataNascimento, String fotoPerfil) {
        this.idUsuario = idUsuario;
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.dataNascimento = dataNascimento;
        this.fotoPerfil = fotoPerfil;
    }

    public void cadastrarUsuario() {
        System.out.println("Cadastrando usuário: " + nome + " " + sobrenome);
    }

    public void atualizarPerfil() {
        System.out.println("Atualizando perfil do usuário: " + nome);
    }

    public void exibirDados() {
        System.out.println("Usuário: " + nome + " " + sobrenome + " (ID: " + idUsuario + ")");
    }
}
