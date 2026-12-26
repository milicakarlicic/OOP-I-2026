package cas11.zadatak06;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Izvestaj {

    public static void upisi(Path putanja, List<Rezervacija> rezervacije)
            throws IOException {
        try (BufferedWriter pisac =
                Files.newBufferedWriter(putanja)) {
            for (Rezervacija rezervacija : rezervacije) {
                pisac.write(rezervacija.toString() + "\n");
            }
        }
    }

}
