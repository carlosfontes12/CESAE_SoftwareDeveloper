package Ex10;

public class ContaBancaria {

    private String iban;
    private String titular;
    private double saldo=0;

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

    public void depositar(double valorDepositado){
        this.saldo=saldo+valorDepositado;
        System.out.println(valorDepositado+"€ depositados na conta " + iban);

    }

    public void levantar(double valorLevantado){
        if (saldo<valorLevantado) {
            System.out.println("Saldo insuficiente na conta");
            System.out.println("Levantamento de "+valorLevantado+" recusado");
        }else {
            this.saldo = saldo - valorLevantado;
            System.out.println(valorLevantado+"€ levantados da conta");
        }
    }

    public void transferencia (String iban, int valorTransferir){
        if (valorTransferir>saldo){
            System.out.println("Saldo insuficiente na conta");
        }
        else {
            System.out.println(valorTransferir+"€ transferidos da conta");
            this.saldo = saldo - valorTransferir;
        }

    }
}
