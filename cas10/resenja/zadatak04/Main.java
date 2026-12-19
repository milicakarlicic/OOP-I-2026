package cas10.zadatak04;

import java.util.*;

public class Main {

    public static <T> void ispisi(List<T> lista) {
        for (T element : lista) {
            System.out.println(element);
        }
        System.out.println("======================================");
    }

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
                new Pesma("Ruski voz", "Bajaga", 350, Zanr.ROCK)
        );
        plejlista.add(
                new Pesma("Tamara", "Magazin", 300, Zanr.POP)
        );
        plejlista.add(
                new Pesma("Du hast", "Rammstein", 258, Zanr.OSTALO)
        );

        ispisi(plejlista);

        System.out.println("Izvodjac: ");
        plejlista.sort(new PorediIzvodjace());
        ispisi(plejlista);

        System.out.println("Trajanje: ");
        plejlista.sort(new PorediTrajanje());
        ispisi(plejlista);
    }
}
