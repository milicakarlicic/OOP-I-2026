package cas11.zadatak05;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class Main {

    static void main() {
        Path putanja = Paths.get("data",
                "rezervacije.txt");

        try {
            List<Rezervacija> rezervacije =
                    UcitavanjeRezervacija.ucitaj(putanja);

            for (Rezervacija rezervacija : rezervacije) {
                System.out.println(rezervacija);
            }
        } catch (IOException e) {
            System.out.println("Problem sa ulazom/izlazom: " +
                    e.getMessage());
        }
    }
}
