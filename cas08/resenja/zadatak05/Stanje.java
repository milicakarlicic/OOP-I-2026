package cas08.zadatak05;

public interface Stanje {
    void plati(Porudzbina porudzbina);
    void posalji(Porudzbina porudzbina);
    void otkazi(Porudzbina porudzbina);
    String naziv();
}
