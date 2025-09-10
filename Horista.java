package atv05;

public class Horista extends Funcionarios {
    private double valorHora;
    private int quantidadeHoras;

    public Horista(long id, String nome, String telefone, int matricula, String endereco,
                   double valorHora, int quantidadeHoras) {
        super(id, nome, telefone, matricula, endereco);
        this.valorHora = valorHora;
        this.quantidadeHoras = quantidadeHoras;
    }

    public double getValorHora() { return valorHora; }
    public void setValorHora(double valorHora) { this.valorHora = valorHora; }

    public int getQuantidadeHoras() { return quantidadeHoras; }
    public void setQuantidadeHoras(int quantidadeHoras) { this.quantidadeHoras = quantidadeHoras; }

    public double calculaSalario() {
        return valorHora * quantidadeHoras;
    }
}