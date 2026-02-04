public abstract class Funcionario {

    private String nome;
    private double salarioBase;
    private double totalVendas;
    private double percentualComissao;

    public Funcionario(String nome, double salarioBase, double totalVendas, double percentualComissao) {
        this.nome = nome;
        this.salarioBase = salarioBase;
        this.totalVendas = totalVendas;
        this.percentualComissao = percentualComissao;
    }

    public double calcularComissao() {
        return totalVendas * percentualComissao;
    }

    public double calcularSalarioFinal() {
        return salarioBase + calcularComissao();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    public double getTotalVendas() {
        return totalVendas;
    }

    public void setTotalVendas(double totalVendas) {
        this.totalVendas = totalVendas;
    }

    public double getPercentualComissao() {
        return percentualComissao;
    }

    public void setPercentualComissao(double percentualComissao) {
        this.percentualComissao = percentualComissao;
    }
    
}
