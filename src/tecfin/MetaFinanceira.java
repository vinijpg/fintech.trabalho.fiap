package tecfin;

import java.time.LocalDate;

public class MetaFinanceira {
    private int idMetaFinanceira;
    private String nomeMeta;
    private double valorMeta;
    private String descricao;
    private LocalDate prazo;

    public MetaFinanceira() { }

    public MetaFinanceira(String nomeMeta, double valorMeta, String descricao, LocalDate prazo) {
        this.nomeMeta = nomeMeta;
        this.valorMeta = valorMeta;
        this.descricao = descricao;
        this.prazo = prazo;
    }

    public void criarMeta() {
        System.out.println("Criando meta: " + nomeMeta + " no valor de R$ " + valorMeta);
    }

    public void exibirMeta() {
        System.out.println("Nome da meta: " + nomeMeta +
                "\nDescrição: " + descricao +
                "\nValor: R$ " + valorMeta +
                "\nData final: " + prazo);
    }
}
