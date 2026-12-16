package br.edu.infnet.fundamentos;

import java.util.Scanner;

public class Calculadora {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

        int opcao = 0;

        do {
            System.out.println("Calculadora!!!");
            System.out.println("1 - Somar");
            System.out.println("2 - Subtrair");
            System.out.println("3 - Multiplicar");
            System.out.println("4 - Dividir");
            System.out.println("5 - Calcular o resto");
            System.out.println("9 - Sair");

            System.out.print("Escolha uma opção: ");

            opcao = sc.nextInt();

            if(opcao >= 0 && opcao <= 5) {
                int primeiroNumero = sc.nextInt();
                int segundoNumero = sc.nextInt();

                int resultado = 0;

                switch (opcao) {
                case 1:
                    resultado = primeiroNumero + segundoNumero;
                    System.out.println("Soma: " + resultado);
                    break;

                case 2:
                    resultado = primeiroNumero - segundoNumero;
                    System.out.println("Subtração: " + resultado);
                    break;

                case 3:
                    resultado = primeiroNumero * segundoNumero;
                    System.out.println("Multiplicação: " + resultado);
                    break;

                case 4:
                    if (segundoNumero != 0) {
                    resultado = primeiroNumero / segundoNumero;
                    System.out.println("Divisão: " + resultado);
                    } else {
                        System.out.println("Não é possível dividir por zero.");
                    }
                    break;

                case 5:
                    if (segundoNumero != 0) {
                        resultado = primeiroNumero % segundoNumero;
                        System.out.println("Resto da divisão: " + resultado);
                    } else {
                        System.out.println("Não é possível dividir por zero.");
                    }
                    break;

                    default:
                        break;

                }

            } else {
                if (opcao == 9) {
                    System.out.println("Say goodbye!");
                } else {
                    System.out.println("Opção inválida!");
                }
            }
        } while (opcao != 9);
		sc.close();
	}
}