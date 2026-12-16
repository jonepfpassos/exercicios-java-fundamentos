package br.edu.infnet.fundamentos;

class Fundamentos {
	public static void main(String[] args) {
        int[] idades = {10,20,30,40,50,60,70,80,90,100,110};
        float[] salarios = {100,200,300,400,500,600,700,800,900,1000,1100};

        for(int i = 0; i < salarios.length; i++) {
            System.out.println("O jogador " + args[i] + ", tem " + idades[i] + " anos e recebe " + salarios[i] + " mil reais");
        }
    }
}