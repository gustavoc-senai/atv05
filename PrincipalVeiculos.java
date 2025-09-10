package atv05;

public class PrincipalVeiculos {
public static void main(String[] args) {
        
        
        Ferrari ferrari1 = new Ferrari();
        Carro carro1 = new Carro();

      
        System.out.println("=== Ferrari 1 ===");
        ferrari1.ligar();
        ferrari1.engatar();
        ferrari1.acelerar();
        ferrari1.frear();
        ferrari1.desligar();
        ferrari1.manobrar();
        
        System.out.println("\n=== Carro 1 ===");
        carro1.ligar();
        carro1.manobrar();
        carro1.acelerar();
        carro1.frear();
        carro1.desligar();
        carro1.manobrar();
    }
}