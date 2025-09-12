package oppgaveb2a;

import java.util.Scanner;  

public class Oppgaveb2b {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);  

        for (int i = 1; i <= 5; i++) {
            System.out.print("Tall " + i + ": ");
            int tall = input.nextInt();  
            System.out.println("Tallet: " + tall);
        }

        input.close(); 
    }
}