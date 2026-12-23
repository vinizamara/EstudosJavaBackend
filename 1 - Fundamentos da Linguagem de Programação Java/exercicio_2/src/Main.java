/*
Escreva um código que receba o tamanho do lado de um quadrado,
calcule sua área e exiba na tela
fórmula: área=lado X lado
*/


import java.util.Scanner;

public class Main {

    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.println("Qual o valor do lado do quadrado?");
        double lado = scanner.nextDouble();

        double areaQuadrado = lado * lado;

        System.out.printf("O valor dá área do quadrado de lado %.2f é %.2f", lado, areaQuadrado);
    }

}
