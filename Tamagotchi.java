package Tamagotchi;
import java.util.Scanner;
public class Tamagotchi {
	public static void main(String[] args) {
	   Scanner sc = new Scanner(System.in);
    Animal meuAnimal = null;

    System.out.println("🐾 Escolha seu bichinho virtual:");
    System.out.println("1 - Cachorro");
    System.out.println("2 - Gato");
    System.out.println("3 - Papagaio");
    int opcao = sc.nextInt();

    switch (opcao) {
        case 1: meuAnimal = new Cachorro(); break;
        case 2: meuAnimal = new Gato(); break;
        case 3: meuAnimal = new Papagaio(); break;
        default:
            System.out.println("Opção inválida!");
            System.exit(0);
    }

    System.out.println("Você escolheu um " + meuAnimal.tipo + "!");
    boolean rodando = true;

    while (rodando) {
        meuAnimal.exibirStatus();
        System.out.println("Escolha uma ação:");
        System.out.println("1 - Brincar");
        System.out.println("2 - Dormir");
        System.out.println("3 - Comer");
        System.out.println("4 - Cuidar da Higiene");
        System.out.println("5 - Cuidar da Saúde");
        System.out.println("0 - Sair");
        int acao = sc.nextInt();

        switch (acao) {
            case 1: meuAnimal.brincar(); break;
            case 2: meuAnimal.dormir(); break;
            case 3: meuAnimal.comer(); break;
            case 4: meuAnimal.cuidarHigiene(); break;
            case 5: meuAnimal.cuidarSaude(); break;
            case 0:
                rodando = false;
                System.out.println("Até logo!");
                break;
            default:
                System.out.println("Opção inválida!");
        }
    }

    sc.close();
}
}