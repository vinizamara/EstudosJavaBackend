/*
Escreva um código onde o usuário entra com um número e
seja gerada a tabuada de 1 até 10 desse número;
 */

import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o número que deseja ver a tabuada: ");
        int numero = scanner.nextInt();

        System.out.println("Tabuada do número: " + numero);
        for(int i = 1; i <= 10; i++){
            System.out.printf("%d x %d = %d %n", numero, i, numero * i);
        }


    }

}
