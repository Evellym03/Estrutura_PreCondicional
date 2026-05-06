package estruturaPreCondicional;

import java.util.Scanner;

public class Exercicio04 {

	public static void main(String[] args) {
			int contador = 1;
			int maiores = 0;
			Scanner ler = new Scanner(System.in);

			while (contador <= 20) {
			System.out.print("Digite a idade da pessoa " + contador + ": ");
			int idade = ler.nextInt();

			if (idade >= 18) {
			maiores++;
			}

			contador++;
			}

			System.out.println("Quantidade de maiores de idade: " + maiores);

			ler.close();
			}


	}


