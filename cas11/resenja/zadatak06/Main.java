package cas11.zadatak06;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class Main {

    static void main() {
        try {
            List<Rezervacija> rezervacije =
                    UcitavanjeRezervacija.ucitaj(Paths.get("data",
                            "rezervacije.txt"));

            Path putanja = Paths.get("target",
                    "rezervacije-izvestaj.txt");

            Files.createDirectories(putanja.getParent());

            Izvestaj.upisi(putanja, rezervacije);
        } catch (IOException e) {
            System.out.println("Problem sa ulazom/izlazom: " +
                    e.getMessage());
        }
    }
}
