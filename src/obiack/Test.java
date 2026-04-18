package obiack;

import java.util.*;

public class Test {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Set<Integer> benutzerTipp = new HashSet<>();

        System.out.println("--- Dein Lotto-Tipp ---");


        while (benutzerTipp.size() < 6) {
            System.out.print((benutzerTipp.size() + 1) + ". Zahl (1-45): ");
            int zahl = scanner.nextInt();

            if (zahl >= 1 && zahl <= 45) {
                if (!benutzerTipp.add(zahl)) {
                    System.out.println("Die Zahl hast du schon gewählt!");
                }
            } else {
                System.out.println("Bitte nur Zahlen zwischen 1 und 45.");
            }
        }


        System.out.print("\nWie viele Ziehungen sollen simuliert werden? ");
        int anzahlZiehungen = scanner.nextInt();

        System.out.println("\n--- Ergebnisse ---");


        for (int i = 1; i <= anzahlZiehungen; i++) {

            Lotto ziehung = new Lotto();

            int treffer = ziehung.check(benutzerTipp);
            boolean zusatz = ziehung.checkZusatz(benutzerTipp);

            System.out.print("Ziehung " + i + ": " + ziehung.toString());
            System.out.println(" -> Treffer: " + treffer + (zusatz ? " + Zusatzzahl!" : ""));
        }

        scanner.close();
    }
}