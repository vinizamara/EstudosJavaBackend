/*
Escreva um código onde o usuário informa um número inicial,
posteriormente irá informar outros N números,
a execução do código irá continuar até que o número informado dividido
pelo primeiro número tenha resto diferente de 0 na divisão,
números menores que o primeiro número devem ser ignorados
 */

import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Informe o número inicial: ");
        int numeroInicial = scanner.nextInt();

        int outroNumero;
        do {
            System.out.println("Informe outro número: ");
            outroNumero = scanner.nextInt();

            if (outroNumero < numeroInicial){
                System.out.println("Número ignorado. Número fornecido é menor que o número inicial, tente novamente.");
            }
        } while (outroNumero % numeroInicial == 0 || outroNumero < numeroInicial);

        System.out.println("Parabéns! Você forneceu um número onde o resto da divisão pelo inicial fornecido é diferente de zero!");
    }

}
