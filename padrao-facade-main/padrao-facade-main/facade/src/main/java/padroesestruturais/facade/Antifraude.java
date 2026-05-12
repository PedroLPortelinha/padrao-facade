package padroesestruturais.facade;

public class Antifraude extends SubsistemaEmprestimo {

    private static Antifraude instancia = new Antifraude();

    private Antifraude() {}

    public static Antifraude getInstancia() { return instancia; }

    @Override
    public boolean verificar(Cliente cliente, double valor) {
        return valor <= (cliente.getRenda() * 10);
    }
}
