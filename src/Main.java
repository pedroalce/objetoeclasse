//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner scanner = new Scanner(System.in);
    Cliente clientePedro = new Cliente();
    Cliente clienteMaria = new Cliente();
    Conta contaMaria = new Conta();
    Conta contaPedro = new Conta();
    clienteMaria.nome = "maria";
    clienteMaria.cpf = "54353535";
    contaMaria.saldo = 500;
    clientePedro.nome = "pedro";
    clientePedro.cpf = "1274687456";
    contaPedro.saldo = 1000;
    contaPedro.transferir(contaMaria, 200);
    System.out.println(contaMaria.saldo);
    System.out.println(contaPedro.saldo);
}
