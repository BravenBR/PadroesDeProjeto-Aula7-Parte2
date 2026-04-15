package org.example;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int escolha;

        do {
            System.out.println("\n=== ESCOLHA O TEMA DO JOGO ===");
            System.out.println("1 - Medieval");
            System.out.println("2 - Futurista");
            System.out.println("3 - Fantasia");
            System.out.println("0 - Sair do programa");
            System.out.print("Digite o número da opção: ");

            escolha = scanner.nextInt();
            JogoFactory fabricaEscolhida = null;

            switch (escolha) {
                case 1:
                    fabricaEscolhida = new MedievalFactory();
                    break;
                case 2:
                    fabricaEscolhida = new FuturistaFactory();
                    break;
                case 3:
                    fabricaEscolhida = new FantasiaFactory();
                    break;
                case 0:
                    System.out.println("\nEncerrando o jogo... Até logo!");
                    break;
                default:
                    System.out.println("\n[ERRO] Opção inválida! Por favor, escolha uma opção do menu.");
                    break;
            }

            if (fabricaEscolhida != null) {
                System.out.println("\n=== INICIANDO O JOGO ===");

                Personagem personagem = fabricaEscolhida.criarPersonagem();
                Arma arma = fabricaEscolhida.criarArma();
                Transporte transporte = fabricaEscolhida.criarTransporte();

                personagem.exibirInfo();
                arma.exibirInfo();
                transporte.exibirInfo();
                System.out.println("-------------------------");

                transporte.viajar();
                personagem.atacar();
                arma.usar();
                personagem.defender();
                arma.guardar();
            }

        } while (escolha != 0);

        scanner.close();
    }
}
