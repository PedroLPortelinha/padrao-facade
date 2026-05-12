package padroesestruturais.facade;

public class Cliente {

    private String nome;
    private String cpf;
    private double renda;
    private boolean temRestricao;

    public Cliente(String nome, String cpf, double renda, boolean temRestricao) {
        this.nome = nome;
        this.cpf = cpf;
        this.renda = renda;
        this.temRestricao = temRestricao;
    }

    public String getNome()         { return nome; }
    public String getCpf()          { return cpf; }
    public double getRenda()        { return renda; }
    public boolean isTemRestricao() { return temRestricao; }

    /**
     * Solicita um empréstimo delegando toda a análise ao EmprestimoFacade.
     */
    public boolean solicitarEmprestimo(double valor) {
        return EmprestimoFacade.verificarEmprestimo(this, valor);
    }
}
