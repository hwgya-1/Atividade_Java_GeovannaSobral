import java.util.Scanner;

public class CalculoMedia {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
 
        //Questão 8; processamento
        System.out.println("Digite a primeira nota:");
        int nota1 = scanner.nextInt();
        System.out.println("Digite a segunda nota:");
        int nota2 = scanner.nextInt();
        System.out.println("Digite a terceira nota:");
        int nota3 = scanner.nextInt();

        double media = (nota1 + nota2 + nota3) /3;

        System.out.println("Sua média é:" + media);

        //Adicional requerido na questão 9; estrutura condicional
        if (media >= 7) {
            System.out.println("Aprovado!"); 
        } else {
            System.out.println("Reprovado!");
        }
        
        scanner.close();

        /*O programa realiza um cálculo simples de média e
         * informa ao final se um aluno foi aprovado ou reprovado.
         */
 }

}