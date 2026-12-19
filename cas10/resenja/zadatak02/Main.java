package cas10.zadatak02;

import java.util.HashSet;
import java.util.Set;

public class Main {

    static void main() {
        Set<Pesma> plejlista = new HashSet<>();

        plejlista.add(
                new Pesma("Tamara", "Bajaga", 258, Zanr.ROCK)
        );
        plejlista.add(
                new Pesma("Du hast", "Rammstein", 258, Zanr.OSTALO)
        );
        plejlista.add(
                new Pesma("Frozen", "Madonna", 288, Zanr.POP)
        );
        plejlista.add(
                new Pesma("Tamara", "Magazin", 300, Zanr.POP)
        );
        plejlista.add(
                new Pesma("Du hast", "Rammstein", 258, Zanr.OSTALO)
        );

        for (Pesma pesma : plejlista) {
            System.out.println(pesma);
        }

    }
}
