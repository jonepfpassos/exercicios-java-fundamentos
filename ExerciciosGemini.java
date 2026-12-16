package br.edu.infnet.fundamentos;

import java.util.Scanner;

public class ExerciciosGemini {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        /*int senhaCorreta = 2026;

        int tentativaCount = 0;

        boolean senhaIncorreta;

        do {
            System.out.print("Digite a senha: ");
            int tentativa = sc.nextInt();

            tentativaCount++;

            senhaIncorreta = (tentativa != senhaCorreta);

            if (senhaIncorreta) {
                System.out.println("Senha Inválida");
            }

        } while (senhaIncorreta);

        System.out.println("Acesso permitido!");
        System.out.println("Quantidade de tentativas: " + tentativaCount);*/

        //--------------------------------------------------------

        /*int subTotal = 2;
        int adicionarProduto = 1;

        double total = 0.0;

        int opcao = 0;

        System.out.println("----------------------------");
        System.out.println("CAIXA REGISTRADORA");

        do {
            System.out.println("1 - Adicionar produto");
            System.out.println("2 - Ver subtotal");
            System.out.println("0 - Finalizar compra");

            opcao = sc.nextInt();

            if (opcao == adicionarProduto) {
                double preco = sc.nextDouble();
                total += preco;
            } else if (opcao == subTotal) {
                System.out.printf("Subtotal: R$ %.2f%n", total);
            } else if (opcao == 0) {
                System.out.println("Compra finalizada!");
            } else {
                System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        System.out.println("");*/

        //----------------------------------------------------------------------

        /* double somaNotas = 0;

        int quantidadeNotas = 0;

        char novaNota = 0;

        do {
            System.out.print("Digite uma nota: ");
            double nota = sc.nextDouble();

            if(nota >= 0.0 && nota <= 10.0) {
                somaNotas += nota;

                quantidadeNotas += 1;
            } else {
                System.out.println("Nota inválida! Digite um valor entre 0 e 10:");
            }

            System.out.println("Deseja inserir outra nota? (s/n)");
            novaNota = sc.next().toLowerCase().charAt(0);

        } while(novaNota == 's'); */

        //-------------------------------------------------------------------------------

//        System.out.print("Digite o número da tabuada que você quer: ");
//        int n = sc.nextInt();
//        int soma = 0;
//
//        for(int i = 1; i <= 10; i++) {
//            int resultado = n * i;
//            System.out.println(n + " x " + (i) + " = " + (resultado)  );
//
//            soma += resultado;
//        }
//
//        System.out.println("Soma total dos resultados: " + soma);

        //---------------------------------------------------------------------

//        System.out.print("Digite o número inicial: ");
//        int nInicial = sc.nextInt();
//        System.out.print("Digite o número final: ");
//        int nFinal = sc.nextInt();
//
//        int soma = 0;
//        int total = 0;
//        int quantidadeNImpares = 0;
//
//        System.out.print("Números pares no intervalo: ");
//        for(int i = nInicial; i <= nFinal; i++) {
//            soma += i;
//            total++;
//
//            if(i % 2 == 0) {
//                System.out.print(i + " ");
//            } else {
//                quantidadeNImpares++;
//            }
//        }
//
//        System.out.println();
//        System.out.println("Quantidade de números ímpares: " + quantidadeNImpares);
//        System.out.println("Média de todos os números: " + ((double) soma / total));

        //--------------------------------------------------------------------------------

        double[] notas = {7.5, 4.0, 9.2, 6.5, 8.0, 5.5};

        double soma = 0.0;
        double maiorNota = 0;

        System.out.print("Notas acima ou na média (7.0): ");
        for(double nota : notas) {
            if(nota > maiorNota) {
                maiorNota = nota;
            }

            if(nota >= 7.0) {
                System.out.print(nota + " ");
            }

            soma += nota;

        }

        System.out.println();

        System.out.println("Maior nota registrada: " + maiorNota);
        System.out.println("Media geral: " + ((double) soma / notas.length));


        sc.close();
    }
}

