package cas11.zadatak02;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Main {

    static void main() {
        Path putanja = Paths.get("data",
                "rezervacije_ispravne.txt");

        try (BufferedReader citac = Files.newBufferedReader(putanja)) {
            String linija;
            while ((linija = citac.readLine()) != null) {
                System.out.println(linija);
            }
        } catch (IOException e) {
            System.err.println(e.getMessage());
        } finally {
            System.out.println("Uvek se izvrsava!");
        }
    }
}
