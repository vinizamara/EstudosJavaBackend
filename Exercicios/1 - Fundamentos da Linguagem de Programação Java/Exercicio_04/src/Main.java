/*
Escreva um código que receba o nome e a idade de 2 pessoas
e imprima a diferença de idade entre elas
 */

import java.time.Year;
import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        int anoAtual = Year.now().getValue();

        Scanner scanner = new Scanner(System.in);

        System.out.println("Qual o seu primeiro nome pessoa 1?");
        String nome1 = scanner.next();

        System.out.println("Qual o ano que você nasceu pessoa 1?");
        int anoNascimento1 = scanner.nextInt();

        System.out.println("Qual o seu primeiro nome pessoa 2?");
        String nome2 = scanner.next();

        System.out.println("Qual o ano que você nasceu pessoa 2?");
        int anoNascimento2 = scanner.nextInt();

        int diferencaIdade = (anoNascimento1 >= anoNascimento2) ? (anoNascimento1 - anoNascimento2) : (anoNascimento2 - anoNascimento1);

        System.out.printf("A diferença de idade entre %s (nasceu em %d) e %s (nasceu em %d) é de %d ano(s).", nome1, anoNascimento1, nome2, anoNascimento2, diferencaIdade);

    }

}
