package padroesestruturais.facade;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ClienteTest {

    @Test
    void deveAprovarEmprestimoClienteValido() {
        Cliente cliente = new Cliente("Ana Carolina", "12345678901", 5000.0, false);
        assertEquals(true, cliente.solicitarEmprestimo(20000.0));
    }

    @Test
    void deveNegarEmprestimoClienteComCpfInvalido() {
        Cliente cliente = new Cliente("Eduardo Lima", "123-INVALIDO", 3000.0, false);
        assertEquals(false, cliente.solicitarEmprestimo(8000.0));
    }

    @Test
    void deveNegarEmprestimoClienteComRendaBaixa() {
        Cliente cliente = new Cliente("Bruno Costa", "98765432100", 800.0, false);
        assertEquals(false, cliente.solicitarEmprestimo(5000.0));
    }

    @Test
    void deveNegarEmprestimoClienteComRestricao() {
        Cliente cliente = new Cliente("Carlos Silva", "11122233344", 4000.0, true);
        assertEquals(false, cliente.solicitarEmprestimo(10000.0));
    }

    @Test
    void deveNegarEmprestimoValorAcimaLimiteAntifraude() {
        Cliente cliente = new Cliente("Diana Souza", "55566677788", 2000.0, false);
        assertEquals(false, cliente.solicitarEmprestimo(50000.0));
    }

    @Test
    void deveAprovarEmprestimoNoLimiteExatoDoAntifraude() {
        Cliente cliente = new Cliente("Fernanda Reis", "99988877766", 3000.0, false);
        assertEquals(true, cliente.solicitarEmprestimo(30000.0));
    }
}
