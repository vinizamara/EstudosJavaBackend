/*
Escreva um código que receba a base e a altura de um retângulo,
calcule sua área e exiba na tela
fórmula: área=base X altura
 */

import java.util.Scanner;

public class Main {

    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.println("Qual o valor da base do retângulo?");
        double base = scanner.nextDouble();

        System.out.println("Qual o valor da altura do retângulo?");
        double altura = scanner.nextDouble();

        double areaRetangulo = altura * base;

        System.out.printf("A área do retângulo de altura %.2f e base %.2f é igual a %.2f", altura, base, areaRetangulo);
    }

}
