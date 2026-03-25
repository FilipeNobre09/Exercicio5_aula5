// RA: 1261947790
// Aluno: Filipe Emanuel Nobre Santos Nogueira
//Data: 25/03/2026

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
       Scanner scan = new Scanner(System.in);
        int soma=0;
       int num = 1;
            while (num != 0) {
                System.out.println("Digite um número para somar ou 0 para sair:");
                num = scan.nextInt();
                soma+=num;
            }

        System.out.printf("Soma dos números: %d", soma);
    }
}
