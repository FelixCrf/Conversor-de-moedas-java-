package aplicativo;


import Calculos.Conversor;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);


        Conversor conversor = new Conversor();

        double valorInserido = conversor.valorInserido;


        System.out.println("Seja bem-vindo ao conversor de moedas!");
        System.out.println("----------------------------");
        System.out.println("Escolha a conversão desejada: ");
        System.out.println("1 - Dólar para Real\n" + "2 - Real para Dólar\n" + "3 - Real para Euro\n" + "4 - Euro para Real");

        int opcao = sc.nextInt();

        switch (opcao) {
            case 1 -> {
                System.out.print("Insira o valor em Dolar: ");
                conversor.valorInserido = sc.nextDouble();
                System.out.printf("Valor convertido de Dolar para Real: R$ %.2f",conversor.opcao1());
            }
            case 2 -> {
                System.out.print("Insira o valor em Real: ");
                conversor.valorInserido = sc.nextDouble();
                System.out.printf("Valor convertido de Real para Dolar: $ %.2f",conversor.opcao2());
            }
            case 3 -> {
                System.out.print("Insira o valor em Real: ");
                conversor.valorInserido = sc.nextDouble();
                System.out.printf("Valor convertido de Real para Euro: $ %.2f",conversor.opcao3());

            }
            case 4 -> {
                System.out.print("Insira o valor em Euro: ");
                conversor.valorInserido = sc.nextDouble();
                System.out.printf("Valor convertido de Euro para Real: R$ %.2f",conversor.opcao4());

            }



            default -> System.out.println("Tente novamente!");
        }





    }
}
