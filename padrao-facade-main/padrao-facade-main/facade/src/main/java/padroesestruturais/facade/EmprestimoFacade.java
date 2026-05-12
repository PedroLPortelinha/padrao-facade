package padroesestruturais.facade;

public class EmprestimoFacade {

    public static boolean verificarEmprestimo(Cliente cliente, double valor) {
        if (!CadastroCentral.getInstancia().verificar(cliente, valor)) return false;
        if (!AnaliseCredito.getInstancia().verificar(cliente, valor))  return false;
        if (!Antifraude.getInstancia().verificar(cliente, valor))      return false;
        return true;
    }
}
