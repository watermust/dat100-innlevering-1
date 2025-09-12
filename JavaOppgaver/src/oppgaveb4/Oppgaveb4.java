package oppgaveb4;

import java.util.Scanner;

public class Oppgaveb4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Skriv inn for x: ");
        double x = input.nextDouble();

        System.out.print("Skriv inn for n: ");
        int n = input.nextInt();

        double resultatMath = Math.pow(x, n);

        double resultatLoop = 1.0;
        int antallGanger  = 0;
        while (antallGanger  < n) {
            resultatLoop *= x;
            antallGanger++;
        }

        System.out.println("\nResultater:");
        System.out.println("Med Math.pow: " + resultatMath);
        System.out.println("Med while-løkke: " + resultatLoop);

        input.close();
    }
}

