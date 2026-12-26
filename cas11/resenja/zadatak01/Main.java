package cas11.zadatak01;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Main {

    static void main() throws IOException {
        Path putanja = Paths.get("data",
                "rezervacije_ispravne.txt");

        BufferedReader citac = Files.newBufferedReader(putanja);
        String linija;
        while ((linija = citac.readLine()) != null) {
            System.out.println(linija);
        }
        citac.close();
    }
}
