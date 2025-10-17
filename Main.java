import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int Jugador1 = sc.nextInt();
        int Jugador2 = sc.nextInt();

        if (Jugador1 < 1 || Jugador1 > 3) {
            System.out.println("ERROR");
        }
        else if (Jugador2 < 1 || Jugador2 > 3) {
            System.out.println("ERROR");
        }

        if (Jugador1 == Jugador2) {
            System.out.println("EMPAT");
        }

        switch (Jugador1) {
            case 1: //pedra
                if(Jugador2 == 2) { //paper
                    System.out.println("Jugador2");
                }
                else if (Jugador2 == 3) {
                    System.out.println("Jugador1");
                }
                break;

            case 2: //paper
                if(Jugador2 == 3) { //tisores
                    System.out.println("Jugador2");
                }
                else if (Jugador2 == 1) { //pedra
                    System.out.println("Jugador1");
                }
                break;

            case 3: //tisora
                if (Jugador2 == 1) { //pedra
                    System.out.println("Jugador2");
                }
                else if (Jugador2 == 2) { //paper
                    System.out.println("Jugador1");
                }
                break;
        }

    }
}