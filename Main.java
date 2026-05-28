import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Cria o leitor de dados
        Scanner scanner = new Scanner(System.in);

        // ==============================
        // EXERCÍCIO 1 - TABUADA COM WHILE
        // ==============================

        System.out.println("Digite um número para ver a tabuada:");

        int numero = scanner.nextInt();

        int contador = 1;

        // Loop while para mostrar a tabuada
        while (contador <= 10) {

            System.out.println(numero + " x " + contador + " = " + (numero * contador));

            contador++;
        }

        // Limpa o ENTER do teclado
        scanner.nextLine();

        // ==================================
        // EXERCÍCIO 2 - MENU COM DO-WHILE
        // ==================================

        int opcao;

        do {

            // Mostra o menu
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Continuar");
            System.out.println("2 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();

            // Limpa o ENTER
            scanner.nextLine();

            // Se escolher continuar
            if (opcao == 1) {

                System.out.println("Digite uma palavra ou frase:");

                String frase = scanner.nextLine();

                System.out.println("Você escreveu: " + frase);

            }

            // Se escolher sair
            else if (opcao == 2) {

                System.out.println("Obrigado por utilizar o nosso sistema, espero que tenha gostado.");

            }

            // Caso digite opção inválida
            else {

                System.out.println("Opção inválida.");

            }

        } while (opcao != 2);

        // Fecha o scanner
        scanner.close();
    }
} 
    

