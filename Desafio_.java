package estruturaPreCondicional;

import java.util.Scanner;

public class Desafio_ {

	public static void main(String[] args) {
		int i, acertos, totalAlunos, somaNotas;
        String resposta, continuar;

        String[] gabarito = {"A","B","C","D","E","A","B","C","D","E"};

        Scanner ler = new Scanner(System.in);

        totalAlunos = 0;
        somaNotas = 0;
        continuar = "S";

        while (continuar.equalsIgnoreCase("S")) {

            acertos = 0;
            i = 0;

            while (i < 10) {
                System.out.print("Resposta da questão " + (i + 1) + ": ");
                resposta = ler.next();

                if (resposta.equalsIgnoreCase(gabarito[i])) {
                    acertos++;
                }

                i++;
            }

            System.out.println("Total de acertos: " + acertos);
            System.out.println("Nota: " + acertos);

            somaNotas = somaNotas + acertos;
            totalAlunos++;

            System.out.print("Outro aluno vai utilizar o sistema? (S/N): ");
            continuar = ler.next();
        }

        double media = (double) somaNotas / totalAlunos;

        System.out.println("Total de alunos: " + totalAlunos);
        System.out.println("Média da turma: " + media);

        ler.close();
	}
	
}

