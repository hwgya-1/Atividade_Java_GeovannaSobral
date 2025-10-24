import java.util.Scanner;

public class ConversaoIdade {
    public static void main (String[] args) {
        Scanner scanner = new Scanner (System.in);

        System.out.println("Informe sua idade:");
        int idade = scanner.nextInt();

        int meses = idade * 12;
        int dias = idade * 365;

        System.out.println("Idade:" + idade);
        System.out.println("Equivale a:" + meses + "meses e " + dias + "dias.");

        scanner.close();

        /*Esse programa é um conversor de idade que faz cálculos simples,
        exibindo quanto equivale a idade de alguém em meses e dias.*/
    }
}