package oppgaveb2a;

import java.util.Scanner;  

public class Oppgaveb2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);  
        System.out.print("Tall: ");  
        int tall = input.nextInt();
        
        System.out.println("Tallet: " + tall);  

        input.close(); 
    }
}
