package modelos;

public class Conta {
    private static int contador = 1;

    private int numero;
    private double saldo;

    public Conta() {
        this.numero = contador++;
        this.saldo = 0;
    }

    public int getNumero() {
        return numero;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        saldo += valor;
    }

    public boolean sacar(double valor) {
        if (valor <= saldo) {
            saldo -= valor;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "Conta " + numero + " | Saldo: " + saldo;
    }
}
