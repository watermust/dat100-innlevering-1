package oppgaveO1;

import java.util.Scanner;

public class OppgaveO1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Skriv inn bruttoinntekt: ");
        double inntekt = input.nextDouble();
        double skatt = 0;

        if (inntekt > 1_410_750) {
            skatt = (inntekt - 1_410_750) * 0.177;
        } else if (inntekt > 942_400) {
            skatt = (inntekt - 942_400) * 0.167;
        } else if (inntekt > 697_150) {
            skatt = (inntekt - 697_150) * 0.137;
        } else if (inntekt > 306_050) {
            skatt = (inntekt - 306_050) * 0.04;
        } else if (inntekt > 217_400) {
            skatt = (inntekt - 217_400) * 0.017;
        } else {
            skatt = 0;
        }

        System.out.println("Trinnskatt: " + skatt + " kr");

        input.close();
    }
}
