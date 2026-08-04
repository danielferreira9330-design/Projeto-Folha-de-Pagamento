package FolhadePagamento;

public class Padrao extends Colaborador {
    
    public Padrao(String nome, String matricula) {
        super(nome, matricula);
    }

    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Extras: R$ 0.00");
        System.out.println("Salário Total: R$ " + calcularSalario());
    }
}