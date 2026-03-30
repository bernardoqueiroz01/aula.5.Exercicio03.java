// Nome: Bernardo Candido de Queiroz
// Matrícula: 1261948200

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner entrada = new Scanner(System.in);
        System.out.print("digite o primeiro numero da operaçao: ");
        double num1 = entrada.nextDouble();

        System.out.print("digite o segundo numero da operaçao: ");
        double num2 = entrada.nextDouble();

        System.out.print("digite qual operaçao voce quer fazer 1-soma, 2-subtraçao, 3-multiplicaçao, 4-divisao: ");
        int operaçao = entrada.nextInt();

        switch (operaçao) {
            case 1:
                double resultadosoma = num1 + num2;
                String formatado = String.format("%.2f", resultadosoma);
                System.out.print(formatado);
                break;

            case 2:
                double resultadosub = num1 - num2;
                String formatado2 = String.format("%.2f", resultadosub);
                System.out.print(formatado2);
                break;
            case 3:
                double resultadomult = num1 * num2;
                String formatado3 = String.format("%.2f", resultadomult);
                System.out.print(formatado3);
                break;
            case 4:
                if (num2 == 0) {
                    System.out.print("divisao por 0 nao é permitida");
                    
                }else{
                double resultadodiv = num1 / num2;
                String formatado4 = String.format("%.2f", resultadodiv);
                System.out.print(formatado4);
                }
                break;
        }
        entrada.close();
    }
}