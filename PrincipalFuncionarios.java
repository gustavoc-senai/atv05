package atv05;

public class PrincipalFuncionarios {
	public static void main(String[] args) {
        Jornada funcionario1 = new Jornada(1, "Carlos", "99999-1111", 123, "Rua A", 20.0, 160);
        Horista funcionario2 = new Horista(2, "Ana", "98888-2222", 456, "Rua B", 25.0, 100);
        Juridica funcionario3 = new Juridica(3, "Empresa X", "97777-3333", 789, "Rua C", 10000.0, 2500.0);

        funcionario1.exibir();
        System.out.println("Salário Jornada: R$" + funcionario1.calculaSalario());
        
        System.out.println("\n");
        
        funcionario2.exibir();
        System.out.println("Salário Horista: R$" + funcionario2.calculaSalario());
        
        System.out.println("\n");
        
        funcionario3.exibir();
        System.out.println("Salário Pessoa Jurídica: R$" + funcionario3.calculaSalario());
        
    }
}
