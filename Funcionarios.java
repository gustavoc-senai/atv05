package atv05;

public abstract class Funcionarios {
    private long id;
    private String nome;
    private String telefone;
    private int matricula;
    private String endereco;

    public Funcionarios(long id, String nome, String telefone, int matricula, String endereco) {
        this.id = id;
        this.nome = nome;
        this.telefone = telefone;
        this.matricula = matricula;
        this.endereco = endereco;
    }

    // Getters e Setters
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public int getMatricula() { return matricula; }
    public void setMatricula(int matricula) { this.matricula = matricula; }

    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }
    
    public void exibir () {
    	System.out.println("ID: " +id +"\n" + "Funcionário: " +nome+ "\n" + "Telefone: " +telefone+ "\n" + "Endereço: " +endereco + "\n" + "Matrícula: " +matricula);
    }

    public abstract double calculaSalario();
}