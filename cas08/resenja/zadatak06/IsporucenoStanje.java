package cas08.zadatak06;

public class IsporucenoStanje implements Stanje {
    @Override
    public void plati(Porudzbina porudzbina) {
        System.out.println("Isporucena porudzbina je vec placena!");
    }

    @Override
    public void posalji(Porudzbina porudzbina) {
        System.out.println("Isporucena porudzbina je vec poslata!");
    }

    @Override
    public void otkazi(Porudzbina porudzbina) {
        System.out.println("Isporucena porudzbina ne moze da se otkaze!");
    }

    @Override
    public void isporuci(Porudzbina porudzbina) {
        System.out.println("Isporucena porudzbina je isporucena!");
    }

    @Override
    public String naziv() {
        return "";
    }
}
