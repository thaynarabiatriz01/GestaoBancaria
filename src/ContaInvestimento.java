public class ContaInvestimento extends Conta {
    private double taxaAdministracao;
    public ContaInvestimento(String numero, String titular, double saldo, double taxaAdministracao) {
        super(numero, titular, saldo);
        this.taxaAdministracao = taxaAdministracao;
    }

    public double getTaxaAdministracao() {
        return taxaAdministracao;
    }

    public void setTaxaAdministracao(double taxaAdministracao) {
        this.taxaAdministracao = taxaAdministracao;
    }

    public void mostrarDados() {
        super.mostrarDados();
        System.out.printf("Taxa de Administração: %.2f%%%n", taxaAdministracao);
    }
    public void mostrarDados(boolean considerarTaxa) {
        if (considerarTaxa) { //
            double projecao = 1.0;
            double saldoProjetado = getSaldo() * (1 + (projecao / 100.0));
            double taxaDecimal = taxaAdministracao / 100.0;
            double saldoLiquido = saldoProjetado * (1 - taxaDecimal);

            System.out.println("=== Dados da Conta de Investimento (Detalhado) ===");
            System.out.println("Número: " + getNumero());
            System.out.println("Titular: " + getTitular());
            System.out.printf("Saldo Inicial: R$ %.2f%n", getSaldo());
            System.out.printf("Taxa de Administração: %.2f%%%n", taxaAdministracao);
            System.out.printf("Saldo Líquido (Após Projeção e Taxa): R$ %.2f%n", saldoLiquido);
        } else {
            mostrarDados();
        }
    }
}