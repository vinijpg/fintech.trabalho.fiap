package tecfin;

import java.time.LocalDate;

public class Transacao {
    private int idTransacao;
    private TipoTransacao tipo;
    private String descricao;
    private double valor;
    private LocalDate data;
    private Categoria categoria;
    private  LocalDate vencimento;
    private double valorDaCota;

}
