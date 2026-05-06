package estruturaPreCondicional;

public class Exercicio02 {

	public static void main(String[] args) { 
		int soma = 0;
	    int i = 1;
		
		while (i <= 15) {
	  
           soma = soma + i; // soma o valor de i a cada volta
           System.out.println("Iteração: " + i + " | Soma atual: " + soma);
           i++;
       }
		System.out.println("A soma de 1 até 15 é: " + soma);
		System.out.println("Fim do código");
	}

}
