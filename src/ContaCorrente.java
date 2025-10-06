public class ContaCorrente extends Conta {

    private double limiteChequeEspecial;
    public ContaCorrente(String numero, String titular, double saldo, double limiteChequeEspecial) {
        super(numero, titular, saldo);
        this.limiteChequeEspecial = limiteChequeEspecial;
    }

    public double getLimiteChequeEspecial() {
        return limiteChequeEspecial;
    }

    public void setLimiteChequeEspecial(double limiteChequeEspecial) {
        this.limiteChequeEspecial = limiteChequeEspecial;
    }


    public void mostrarDados() {
        super.mostrarDados();
        System.out.printf("Limite Ch. Especial: R$ %.2f%n", limiteChequeEspecial);
    }


    public void mostrarDados(boolean detalharLimite) {
        mostrarDados();

        if (detalharLimite) {
            double saldoDisponivel = getSaldo() + limiteChequeEspecial;
            System.out.printf("Saldo Disponível (Saldo + Limite): R$ %.2f%n", saldoDisponivel); //
        }
    }
}