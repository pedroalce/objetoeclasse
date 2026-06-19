
void main() {
    Scanner scanner = new Scanner(System.in);

    try {
        Cliente clientePedro = Cliente.gerarCliente("pedro", "15428434752");
        Cliente clienteMaria = Cliente.gerarCliente("maria", "15376534317");
        Conta contaPedro = Conta.gerarConta(clientePedro, 0);
        Conta contaMaria = Conta.gerarConta(clienteMaria, 0);

        contaPedro.adicionarSaldo(1000);
        contaMaria.adicionarSaldo(500);

        contaPedro.transferirSaldo(contaMaria, 200);

        System.out.println(clientePedro);
        System.out.println(clienteMaria);

    } catch (Exception e) {
        System.err.println("erro ao criar cliente" + e.getMessage());
    }



}


