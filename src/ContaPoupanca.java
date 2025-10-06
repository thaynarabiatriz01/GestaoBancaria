public class ContaPoupanca extends Conta {
    private double taxaRendimentoMensal;
    public ContaPoupanca(String numero, String titular, double saldo, double taxaRendimentoMensal) {
        super(numero, titular, saldo);
        this.taxaRendimentoMensal = taxaRendimentoMensal;
    }


    public double getTaxaRendimentoMensal() {
        return taxaRendimentoMensal;
    }

    public void setTaxaRendimentoMensal(double taxaRendimentoMensal) {
        this.taxaRendimentoMensal = taxaRendimentoMensal;
    }
    public void mostrarDados() {
        super.mostrarDados();
        System.out.printf("Taxa Rend. Mensal: %.2f%%%n", taxaRendimentoMensal);
    }

    public void mostrarDados(boolean emTaxaAnual) {
        super.mostrarDados();
        if (emTaxaAnual) { //
            double taxaAnual = taxaRendimentoMensal * 12;
            System.out.printf("Taxa Rend. Anual Aprox.: %.2f%%%n", taxaAnual);
        } else { //
            System.out.printf("Taxa Rend. Mensal: %.2f%%%n", taxaRendimentoMensal);
        }
    }
}