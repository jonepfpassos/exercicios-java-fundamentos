package br.edu.infnet.fundamentos;

public class PerfilFormatado {
	
	public static void main(String[] args) {
		String nome = "Jone Peterson";	
		String profissao = "Programador";
		int idade = 26;
		String estado = "Rio Grande do Sul";
		double altura = 1.6;
		boolean aluno = false;
		String cidade = "Capão da Canoa";
		double salario = 4000.00;
		String empresa = "Mhnet";
		
		System.out.println("Cadastramento:");
		System.out.println("O meu nome é " + nome + " e sou " + profissao + ".");
		System.out.println("Tenho " + idade + " anos e sou natural do " + estado + ".");
		System.out.println("Tenho " + altura + " metros de altura, moro na cidade de " + cidade + ".");
		System.out.println("Atualmente, eu tenho o salário de R$" + salario + " na " + empresa + "!");

		if (aluno) {
		System.out.println("Também atuo como professor");
		}
		else {
		System.out.println("Não atuo como professor");
		}
		
		// operadores ternarios
		
		String situacao = aluno ? "Também" : "Não";
		
		System.out.println(situacao + " atuo como professor.");
		
	}
}