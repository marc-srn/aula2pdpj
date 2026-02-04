public class Diretor extends Funcionario implements Autenticavel{

    public Diretor(String nome, double salarioBase, double totalVendas, double percentualComissao) {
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
