package cas10.zadatak07;

import java.util.*;

public class Main {

    static void main() {
        Map<Pesma, List<Integer>> pesme = new TreeMap<>();

        pesme.put(new Pesma("Frozen", "Madonna", 288, Zanr.POP),
                Arrays.asList(4, 1, 5, 3, 3, 5));
        pesme.put(new Pesma("Ruski voz", "Bajaga", 350, Zanr.ROCK),
                Arrays.asList(4, 5, 5, 5));
        pesme.put(new Pesma("Du hast", "Rammstein", 258, Zanr.OSTALO),
                Arrays.asList(4, 5));
        pesme.put(new Pesma("Tamara", "Magazin", 298, Zanr.OSTALO),
                Arrays.asList(1, 5, 3, 5, 2, 1));
        pesme.put(new Pesma("Tamara", "Bajaga", 299, Zanr.OSTALO),
                Arrays.asList(1, 5, 3, 5, 5, 4, 3));
        pesme.put(new Pesma("Du hast", "Rammstein", 305, Zanr.OSTALO),
                Arrays.asList(1, 5, 3, 5, 5, 5));

//        iteriranje kroz mapu (1. nacin):
//        for (Pesma pesma : pesme.keySet()) {
//            System.out.println(pesma.getNaslov() + " - " +
//                    pesma.getIzvodjac() + ": " + pesme.get(pesma));
//        }

//        iteriranje kroz mapu (2. nacin):
        for (Map.Entry<Pesma, List<Integer>> par : pesme.entrySet()) {
            Pesma pesma = par.getKey();
            System.out.println(pesma.getNaslov() +
                    " - " + pesma.getIzvodjac() +
                    ": " + par.getValue());
        }
    }
}
