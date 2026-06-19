public class Conta {
    private double saldo;
    private final Cliente cliente;

    public Conta(Cliente cliente, double saldo) {
        this.cliente = cliente;
        this.saldo = saldo;
    }

    private static boolean validarCliente(Cliente cliente) {
        return cliente != null;
    }

    private static boolean validarSaldo(double saldo) {
        return saldo > 0;
    }

    public static Conta gerarConta(Cliente cliente, double saldo) throws Exception {
        boolean clienteValido = validarCliente(cliente);
        boolean saldoValido = validarSaldo(saldo);

        if (!clienteValido) {
            throw new Exception("cliente invalido");
        } else if (!saldoValido) {
            throw new Exception("valor de saldo invalido");
        }

        return new Conta(cliente, saldo);


    }

    public void transferirSaldo(Conta conta, double valor) throws Exception {

        this.retirarSaldo(valor);
        conta.adicionarSaldo(valor);

    }

    public void adicionarSaldo(double valor) {
        this.saldo = this.saldo + valor;
    }

    public double consultarSaldo() {
        return this.saldo;
    }

    public void retirarSaldo(double valor) throws Exception { //esse metodo deve subtrair o seu proprio saldo e nao deve ser possivel subtrair para um saldo negativo (validar saldo negativo)

        if (this.saldo - valor < 0) {
            throw new Exception("saldo insuficiente");
        }
        this.saldo = this.saldo - valor;
    }

}