public class Secretario extends Funcionario {

    public Secretario(String nome, double salarioBase, double totalVendas, double percentualComissao) {
        super(nome, salarioBase, totalVendas, percentualComissao);
    }
    
    @Override 
    public double calcularSalarioFinal() {
        return super.calcularSalarioFinal();
    }
}
