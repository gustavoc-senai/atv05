package atv05;

public class Juridica extends Funcionarios {
    private double valorBruto;
    private double imposto;

    public Juridica(long id, String nome, String telefone, int matricula, String endereco,
                          double valorBruto, double imposto) {
        super(id, nome, telefone, matricula, endereco);
        this.valorBruto = valorBruto;
        this.imposto = imposto;
    }

    public double getValorBruto() { return valorBruto; }
    public void setValorBruto(double valorBruto) { this.valorBruto = valorBruto; }

    public double getImposto() { return imposto; }
    public void setImposto(double imposto) { this.imposto = imposto; }

    public double calculaSalario() {
        return valorBruto - imposto;
    }
}