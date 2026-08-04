package FolhadePagamento;

public class Colaborador {
    protected static final double SALARIO_BASE = 2000.00;
    private String nome;
    private String matricula;

    public Colaborador(String nome, String matricula) {
        this.nome = nome;
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public double calcularSalario() {
        return SALARIO_BASE;
    }

    public void exibirInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Salário Base: R$ " + calcularSalario());
    }
}