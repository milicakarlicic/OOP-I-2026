package cas11.zadatak04;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Main {

    static void main() {
        Path putanja = Paths.get("data",
                "rezervacije.txt");

        try (BufferedReader citac =
                     Files.newBufferedReader(putanja)) {
            String linija;
            while ((linija = citac.readLine()) != null) {
                try {
                    System.out.println(
                            ParsiranjeRezervacije.parsirajRezervaciju(linija));
                } catch (NeispravanRedIzuzetak e) {
                    System.out.println(e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Problem sa ulazom/izlazom: " + e.getMessage());
        }
    }
}
