//import java.util.Scanner;
//
//public class Main{
//    public static void main(String[]args){
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.println("Insira um número: ");
//        int numeroSolicitado = scanner.nextInt();
//
//        if (numeroSolicitado % 2 == 0){
//            System.out.println("Esse número é Par!");
//        } else {
//            System.out.println("Esse número é ímpar!");
//        }
//
//    }
//}


//import java.util.Scanner;
//
//public class Main{
//    public static void main(String[]args){
//        Scanner scanner = new Scanner(System.in);
//        int numeroMaior = 0;
//
//            System.out.println("Insira o primeiro número: ");
//            int numeroSolicitado1 = scanner.nextInt();
//            if (numeroSolicitado1 > numeroMaior){
//                numeroMaior = numeroSolicitado1;
//            }
//            System.out.println("Insira o segundo número: ");
//            int numeroSolicitado2 = scanner.nextInt();
//            if (numeroSolicitado2 > numeroMaior){
//                numeroMaior = numeroSolicitado2;
//            }
//            System.out.println("Insira o terceiro e último número: ");
//            int numeroSolicitado3 = scanner.nextInt();
//            if (numeroSolicitado3 > numeroMaior){
//                numeroMaior = numeroSolicitado3;
//            }
//        System.out.println("O maior número é " + numeroMaior);
//
//        }
//
//
//    }

import java.sql.SQLOutput;
import java.util.Scanner;

public class Main{
    public static void main(String[]args){
        Scanner scanner = new Scanner(System.in);
        String operacaoEscolhida = "";

        System.out.println("CALCULADORA SIMPLES");

        System.out.println("+ -> adição");
        System.out.println("- -> subtração");
        System.out.println("* -> multiplicação");
        System.out.println("/ -> divisão");

        System.out.println("INSIRA O PRIMEIRO NÚMERO: ");
        float primeiroNumero = scanner.nextFloat();
        System.out.println("INSIRA A OPERAÇÃO: ");
        String operacao = scanner.next();

        if (operacao.equals("+") || operacao.equals("-") || operacao.equals("*") || operacao.equals("/")){
            operacaoEscolhida = operacao;
        } else {
            System.out.println("Escolha uma operação válida! ");
            System.out.println("INSIRA A OPERAÇÃO: ");
            operacao = scanner.next();
            operacaoEscolhida = operacao;
        }


        System.out.println("INSIRA O SEGUNDO NÚMEORO: ");
        float segundoNumero = scanner.nextFloat();


        float soma = primeiroNumero + segundoNumero;
        float subtracao = primeiroNumero - segundoNumero;
        float multiplicacao = primeiroNumero * segundoNumero;
        float divisao = primeiroNumero / segundoNumero;

//        if (operacaoEscolhida.equals("+")){
//            System.out.println(soma);
//        } else if (operacaoEscolhida.equals("-")) {
//            System.out.println(subtracao);
//        } else if (operacaoEscolhida.equals("*")) {
//            System.out.println(multiplicacao);
//        } else if (operacaoEscolhida.equals("/")) {
//            System.out.println(divisao);
//        } else{
//            System.out.println("INVÁLIDO");
//        }

        switch (operacaoEscolhida){
            case "+":
                System.out.println(soma);
                break;
            case "-":
                System.out.println(subtracao);
                break;
            case "*":
                System.out.println(multiplicacao);
                break;
            case "/":
                System.out.println(divisao);
                break;
            default:
                System.out.println("INVÁLIDO");
        }


    }
}