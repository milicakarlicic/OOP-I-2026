package cas10.zadatak03;

import java.util.Set;
import java.util.TreeSet;

public class Main {

    static void main() {
        Set<Pesma> omiljene = new TreeSet<>();

        omiljene.add(
                new Pesma("Tamara", "Bajaga", 258, Zanr.ROCK)
        );
        omiljene.add(
                new Pesma("Du hast", "Rammstein", 258, Zanr.OSTALO)
        );
        omiljene.add(
                new Pesma("Frozen", "Madonna", 288, Zanr.POP)
        );
        omiljene.add(
                new Pesma("Tamara", "Magazin", 300, Zanr.POP)
        );
        omiljene.add(
                new Pesma("Du hast", "Rammstein", 258, Zanr.OSTALO)
        );

        for (Pesma pesma : omiljene) {
            System.out.println(pesma);
        }
    }
}
