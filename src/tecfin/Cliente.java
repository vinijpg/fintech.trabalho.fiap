package tecfin;

import java.time.LocalDate;
import java.util.List;

public class Cliente {

    private int idUsuario;
    private String nome;
    private String sobrenome;
    private LocalDate dataNascimento;
    private String fotoPerfil;
    private String cpf;

    private List<Telefone> telefones;
    private List<Email> emails;
    private List<Transacao> transacoes;
    private List<MetaFinanceira> metas;
    private List<Investimentos> investimentos;

    public Cliente() { }

    public Cliente(int idUsuario, String nome, String sobrenome, LocalDate dataNascimento, String fotoPerfil) {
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
