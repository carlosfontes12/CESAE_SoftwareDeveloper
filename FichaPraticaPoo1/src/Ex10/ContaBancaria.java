package Ex10;

public class ContaBancaria {

    private String iban;
    private String titular;
    private double saldo = 0;

    public ContaBancaria(String iban, String titular) {
        this.iban = iban;
        this.titular = titular;
    }

    public String getIban() {
        return iban;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valorDepositado) {
        this.saldo = saldo + valorDepositado;
        System.out.println(valorDepositado + "€ depositados na conta " + iban);

    }

    public void levantar(double valorLevantado) {
        if (saldo < valorLevantado) {
            System.out.println("Saldo insuficiente na conta");
            System.out.println("Levantamento de " + valorLevantado + " recusado");
        } else {
            this.saldo = saldo - valorLevantado;
            System.out.println(valorLevantado + "€ levantados da conta");
        }
    }

    public void transferencia(ContaBancaria contaDestino, double valorTransferir) {
        if (valorTransferir > saldo) {
            System.out.println("Saldo insuficiente na conta " + iban);
            System.out.println(
                    "Transferência de " + valorTransferir + "€ recusada" + " para a conta " + contaDestino.getIban());
        } else {
            this.saldo = saldo - valorTransferir;
            System.out.println(valorTransferir + "€ transferidos da conta " + iban + " para a conta " + contaDestino.getIban());
        }

    }
}
