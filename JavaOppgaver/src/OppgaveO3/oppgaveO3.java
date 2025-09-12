package OppgaveO3;

import java.util.Scanner;

public class oppgaveO3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n;
    
        while (true) {
            System.out.print("Skriv inn et heltall n > 0: ");
            n = input.nextInt();
            if (n > 0) {
                break;
            } else {
                System.out.println("Ugyldig verd, n må være større enn 0");
            }
        }

        long resultat = 1;
        for (int i = 1; i <= n; i++) {
            resultat *= i;
        }

        System.out.println(n + "! = " + resultat);

        input.close();
    }
}

