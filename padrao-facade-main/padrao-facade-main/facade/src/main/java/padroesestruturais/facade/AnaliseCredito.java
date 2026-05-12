package padroesestruturais.facade;

public class AnaliseCredito extends SubsistemaEmprestimo {

    private static AnaliseCredito instancia = new AnaliseCredito();

    private AnaliseCredito() {}

    public static AnaliseCredito getInstancia() { return instancia; }

    @Override
    public boolean verificar(Cliente cliente, double valor) {
        if (cliente.isTemRestricao()) return false;
        return cliente.getRenda() >= 1500.0;
    }
}
