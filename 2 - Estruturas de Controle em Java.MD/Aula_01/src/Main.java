public class Main {

    public static void main(String[] args) {

        // 1. if, else if e else
        int nota = 7;
        if (nota >= 7) {
            System.out.println("Aprovado");
        } else if (nota >= 5) {
            System.out.println("Recuperação");
        } else {
            System.out.println("Reprovado");
        }

        // 2. switch case
        int dia = 2;
        switch (dia) {
            case 1 -> System.out.println("Domingo");
            case 2 -> System.out.println("Segunda-feira");
            case 3 -> System.out.println("Terça-feira");
            default -> System.out.println("Outro dia");
        }

        // 3. for
        for (int i = 1; i <= 3; i++) {
            System.out.println("for: " + i);
        }

        // 4. for-each
        String[] frutas = {"Maçã", "Banana", "Uva"};
        for (String fruta : frutas) {
            System.out.println("for-each: " + fruta);
        }

        // 5. while
        int contador = 1;
        while (contador <= 3) {
            System.out.println("while: " + contador);
            contador++;
        }

        // 6. do while
        int numero = 1;
        do {
            System.out.println("do-while: " + numero);
            numero++;
        } while (numero <= 3);
    }
}
