
package FolhadePagamento;

public class Comissionado extends Colaborador {
    private double valorVendas;
    private double percentualComissao;

    public Comissionado(String nome, String matricula, double valorVendas, double percentualComissao) {
        super(nome, matricula);
        this.valorVendas = valorVendas;
        this.percentualComissao = percentualComissao;
    }

    @Override
    public double calcularSalario() {
        double comissao = valorVendas * (percentualComissao / 100);
        return super.calcularSalario() + comissao;
    }

    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        double comissao = valorVendas * (percentualComissao / 100);
        System.out.println("Comissão: R$ " + comissao);
        System.out.println("Salário Total: R$ " + calcularSalario());
    }
}