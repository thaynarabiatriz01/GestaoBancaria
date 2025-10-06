public class Conta {

    private String numero;
    private String titular;
    private double saldo;


    public Conta(String numero, String titular, double saldo) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldo;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }


    public void mostrarDados() {
        System.out.println("--- Dados da Conta ---");
        System.out.println("Número: " + numero);
        System.out.println("Titular: " + titular);
        System.out.printf("Saldo: R$ %.2f%n", saldo);
    }


    public void mostrarDados(double projecaoMensal) {
        mostrarDados();


        double saldoProjetado = saldo * (1 + (projecaoMensal / 100.0));

        System.out.printf("Projeção de Saldo (após %.2f%%): R$ %.2f%n", projecaoMensal, saldoProjetado);
    }
}