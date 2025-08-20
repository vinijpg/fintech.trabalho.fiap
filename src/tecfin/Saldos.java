package tecfin;

public class Saldos {
    private int idSaldos;
    private double saldoAtual;
    private double despesasDoMes;

    public Saldos() { }

    public Saldos(double saldoAtual, double despesasDoMes) {
        this.saldoAtual = saldoAtual;
        this.despesasDoMes = despesasDoMes;
    }

    public void exibirSaldo() {
        System.out.println("Saldo atual: R$ " + saldoAtual);
        System.out.println("Despesas: R$ " + despesasDoMes);
    }

}
