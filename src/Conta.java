public class Conta {
    double saldo;

    void depositar(double valor) {
        saldo = saldo + valor;
    }

    void sacar(double valor) {
        saldo = saldo - valor;
    }

    void transferir(Conta destino, double valor) {
        if (saldo >= valor) {
            saldo -= valor;
            destino.saldo += valor;
        }
    }

}