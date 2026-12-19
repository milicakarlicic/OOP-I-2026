package cas10.zadatak01;

import java.util.LinkedList;
import java.util.List;

public class Main {

    static void main() {
        List<Pesma> plejlista = new LinkedList<>();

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
