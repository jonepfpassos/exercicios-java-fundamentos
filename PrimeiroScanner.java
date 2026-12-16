package br.edu.infnet.fundamentos;

import java.util.Scanner;

public class PrimeiroScanner {
	public static void main(String[] args){
		
		Scanner sc = new Scanner(System.in); //new instancia um objeto
		
		String nome = null;
		boolean nomeVazio = false;
		
		
		do {
			System.out.print("Digite o seu nome: ");
			nome = sc.nextLine();
			
			nomeVazio = nome.isBlank();

			if (nomeVazio) {
				System.out.println("o nome não pode ficar vazio!");
			}
			
		} while (nomeVazio);

		System.out.println("Maravilha!!! Bom te receber, " + nome + "!");

        System.out.printf("Quantidade de caracteres: %d\n", nome.length());

        System.out.printf("Nome minúsculo: %s\n", nome.toLowerCase());
        System.out.printf("Nome maiúsculo: %s\n", nome.toUpperCase());
        System.out.printf("Nome normal: %s\n", nome);

        if(nome.equalsIgnoreCase("Maykon")) {
            System.out.println("Vai ganhar um prêmio!!!");
        }

		sc.close();
	}
}	
