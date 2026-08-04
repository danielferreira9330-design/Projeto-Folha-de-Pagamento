
package FolhadePagamento;

public class Producao extends Colaborador {
    private int quantidadeProduzida;
    private double valorPorUnidade;

    public java.lang.String getNome() {
        return super.getNome();
    }

    public Producao(String nome, String matricula, int quantidadeProduzida, double valorPorUnidade) {
        super(nome, matricula);
        this.quantidadeProduzida = quantidadeProduzida;
        this.valorPorUnidade = valorPorUnidade;
    }

    @Override
    public double calcularSalario() {
        double bonus = quantidadeProduzida * valorPorUnidade;
        return super.calcularSalario() + bonus;
    }

    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        double bonus = quantidadeProduzida * valorPorUnidade;
        System.out.println("Bônus de Produção: R$ " + bonus);
        System.out.println("Salário Total: R$ " + calcularSalario());
    }
}