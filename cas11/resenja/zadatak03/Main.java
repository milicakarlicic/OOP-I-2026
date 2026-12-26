package cas11.zadatak03;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Main {

    private static Rezervacija parsirajRezervaciju(String linija)
            throws IllegalArgumentException {
        String[] delovi = linija.split(",");

        if (delovi.length != 4) {
            throw new IllegalArgumentException("Nevalidna linija!");
        }

        int godine = Integer.parseInt(delovi[2]);

        return new Rezervacija(
                delovi[0],
                delovi[1],
                godine,
                delovi[3]
        );
    }

    static void main() {
        Path putanja = Paths.get("data",
                "rezervacije.txt");

        try (BufferedReader citac =
                     Files.newBufferedReader(putanja)) {
            String linija;
            while ((linija = citac.readLine()) != null) {
                try {
                    System.out.println(parsirajRezervaciju(linija));
                } catch (NumberFormatException e) {
                    System.out.println("Los format broja: "
                            + e.getMessage());
                } catch (IllegalArgumentException e) {
                    System.out.println("Los format linije: "
                            + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Problem sa ulazom/izlazom: " + e.getMessage());
        }
    }
}
