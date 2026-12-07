package cas08.zadatak06;

public interface Stanje {
    void plati(Porudzbina porudzbina);
    void posalji(Porudzbina porudzbina);
    void otkazi(Porudzbina porudzbina);
    void isporuci(Porudzbina porudzbina);
    String naziv();
}
