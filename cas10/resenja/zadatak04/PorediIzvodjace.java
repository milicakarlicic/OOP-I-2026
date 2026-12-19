package cas10.zadatak04;

import java.util.Comparator;

public class PorediIzvodjace implements Comparator<Pesma> {
    @Override
    public int compare(Pesma o1, Pesma o2) {
        return o1.getIzvodjac().compareTo(o2.getIzvodjac());
    }
}
