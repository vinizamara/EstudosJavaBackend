/*
Escreva um código que o usuário entre com um primeiro número,
um segundo número maior que o primeiro e escolhe entre a opção par e impar,
com isso o código deve informar todos os números pares ou ímpares
(de acordo com a seleção inicial) no intervalo de números informados,
incluindo os números informados e em ordem decrescente;
 */

import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o primeiro número da sequência: ");
        int primeiroNumero = scanner.nextInt();

        int segundoNumero;
        System.out.println("Digite o ultimo número da sequência: ");
        boolean opcaoInvalida;
        do {
            segundoNumero = scanner.nextInt();
            opcaoInvalida = segundoNumero <= primeiroNumero;

            if(opcaoInvalida){
                System.out.println("O segundo número deve ser maior que o primeiro");
            }

        } while(opcaoInvalida);

        System.out.println("Deseja que seja mostrado par ou ímpar?");
        String escolhaParImpar;
        do{
            escolhaParImpar = scanner.next();
            opcaoInvalida = !escolhaParImpar.equalsIgnoreCase("PAR") && !escolhaParImpar.equalsIgnoreCase("ÍMPAR");

            if (opcaoInvalida){
                System.out.println("Você deve digitar a palavra Par ou a palavra Ímpar");
            }

        } while (opcaoInvalida);

        System.out.println("Segue a sequência de números " + (escolhaParImpar.equalsIgnoreCase("PAR") ? "PARES" : "ÍMPARES"));
        if (escolhaParImpar.equalsIgnoreCase("PAR")){
            for (int i = segundoNumero; i >= primeiroNumero; i--){
                if (i % 2 == 0){
                    System.out.println(i);
                }
            }
        }
        else {
            for (int i = segundoNumero; i >= primeiroNumero; i--){
                if (i % 2 == 1){
                    System.out.println(i);
                }
            }
        }

    }



}
