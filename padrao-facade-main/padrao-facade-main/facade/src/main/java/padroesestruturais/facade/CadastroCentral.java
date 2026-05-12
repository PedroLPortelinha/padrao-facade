package padroesestruturais.facade;

public class CadastroCentral extends SubsistemaEmprestimo {

    private static CadastroCentral instancia = new CadastroCentral();

    private CadastroCentral() {}

    public static CadastroCentral getInstancia() { return instancia; }

    @Override
    public boolean verificar(Cliente cliente, double valor) {
        String cpfNumeros = cliente.getCpf().replaceAll("[^0-9]", "");
        return cpfNumeros.length() == 11;
    }
}
