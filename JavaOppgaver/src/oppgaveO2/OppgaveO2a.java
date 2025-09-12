package oppgaveO2;

import java.util.Scanner;

public class OppgaveO2a {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

       
        for (int studentNr = 1; studentNr <= 10; studentNr++) {
            System.out.print("Poengsum for student " + studentNr + ": ");
            int poeng = input.nextInt();

            
            if (poeng >= 90) {
                System.out.println("Karakter: A");
            } else if (poeng >= 80) {
                System.out.println("Karakter: B");
            } else if (poeng >= 70) {
                System.out.println("Karakter: C");
            } else if (poeng >= 60) {
                System.out.println("Karakter: D");
            } else if (poeng >= 50) {
                System.out.println("Karakter: E");
            } else {
                System.out.println("Karakter: F");
            }

            System.out.println(); 
        }

        input.close();
    }
}

