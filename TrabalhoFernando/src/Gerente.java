public class Gerente extends Funcionario implements Autenticavel {

    public Gerente(String nome, double salarioBase, double totalVendas, double percentualComissao) {
        super(nome, salarioBase, totalVendas, percentualComissao);
    }

    @Override 
    public double calcularSalarioFinal() {
        return super.calcularSalarioFinal();
    }

    @Override
    public boolean login(String usuario, String senha){
        return true;
    }
}
