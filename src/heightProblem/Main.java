package heightProblem;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantas pessoas serão digitadas? ");
        int nPessoas = sc.nextInt();

        String[] nomes = new String[nPessoas];
        int[] idades = new int[nPessoas];
        double[] alturas = new double[nPessoas];

        for (int i = 0; i<nPessoas; i++) {
            System.out.println("Dados da " + (i+1) + "a pessoa:");
            System.out.print("Nome: ");
            nomes[i] = sc.next();
            System.out.print("Idade: ");
            idades[i] = sc.nextInt();
            System.out.print("Altura: ");
            alturas[i] = sc.nextDouble();
        }

        double soma = 0;
        for (int i = 0;i<nPessoas;i++) {
            soma += alturas[i];
        }

        double heightAvg = soma / nPessoas;
        System.out.println();
        System.out.printf("Altura média: %.2f%n", heightAvg);

        int count = 0;
        for (int i = 0;i<nPessoas;i++) {
            if (idades[i] < 16) {
                count += 1;
            }
        }

        double percent = count*100 / nPessoas;
        System.out.printf("Pessoas com menos de 16 anos: %.1f%%%n", percent);
        for (int i = 0;i<nPessoas;i++) {
            if (idades[i] < 16) {
                System.out.println(nomes[i]);
            }
        }


    }
}
