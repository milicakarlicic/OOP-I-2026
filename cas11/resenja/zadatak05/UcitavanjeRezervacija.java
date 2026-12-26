package cas11.zadatak05;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedList;
import java.util.List;

public class UcitavanjeRezervacija {

    public static List<Rezervacija> ucitaj(Path putanja)
    throws IOException {
        List<Rezervacija> rezervacije = new LinkedList<>();

        try (BufferedReader citac =
                Files.newBufferedReader(putanja)) {
            String linija;
            while ((linija = citac.readLine()) != null) {
                try {
                    rezervacije.add(
                            ParsiranjeRezervacije.parsirajRezervaciju(linija));
                } catch (NeispravanRedIzuzetak e) {
                    System.out.println(e.getMessage());
                }
            }
        }

        return rezervacije;
    }
}
