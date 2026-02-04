public class Engenheiro extends Funcionario{

    public Engenheiro(String nome, double salarioBase, double totalVendas, double percentualComissao) {
        super(nome, salarioBase, totalVendas, percentualComissao);
    }
    
    @Override 
    public double calcularSalarioFinal() {
        return super.calcularSalarioFinal();
    }
    @Override 
    public double calcularComissao() {
        return super.calcularComissao();
    }
}
