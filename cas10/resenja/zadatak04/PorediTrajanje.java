package cas10.zadatak04;

import java.util.Comparator;

public class PorediTrajanje implements Comparator<Pesma> {
    @Override
    public int compare(Pesma o1, Pesma o2) {
        return -Integer.compare(o1.getTrajanje(), o2.getTrajanje());
    }
}
