/*
Escreva um código que receba o nome e o ano de nascimento
de alguém e imprima na tela a seguinte mensagem:
"Olá 'Fulano' você tem 'X' anos"
*/

import java.time.Year;
import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        int anoAtual = Year.now().getValue();

        Scanner scanner = new Scanner(System.in); // Chama o scanner e fala para ele ler o fluxo de entrada padrão, o seja, terminal.
        System.out.println("Qual é o seu primeiro nome?");
        String nome = scanner.next();

        System.out.printf("Prazer %s, Qual é seu ano de nascimento? %n", nome);
        int anoNascimento = scanner.nextInt();

        int idade = anoAtual - anoNascimento;
        System.out.printf("Olá '%s', você tem '%d' anos", nome, idade);
    }

}
