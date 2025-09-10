package atv05;

public class PrincipalComputador {
	public static void main(String[] args) {
		
		Gamer gamer = new Gamer ();
		Home home = new Home ();
		
		
		System.out.println("- COMPUTADOR 1 - \n");
		gamer.ligar();
		gamer.reiniciar();
		gamer.desligar();
		gamer.carregandoSistema();
		
		System.out.println("\n- COMPUTADOR 2 - \n");
		home.ligar();
		home.reiniciar();
		home.desligar();
		home.carregandoSistema();
		
	}
}
