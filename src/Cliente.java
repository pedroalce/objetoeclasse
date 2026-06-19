public class Cliente {
    private String nome;
    private String cpf;

    private Cliente(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;

    }

    public static Cliente gerarCliente(String nome, String cpf) throws Exception {
        boolean cpfValido = validarCpf(cpf);

        if (!cpfValido) {
            throw new Exception("cpf invalido");
        }
        return new Cliente(nome, cpf);

    }

    private static boolean validarCpf(String cpf) {
        return true;
    }


}

