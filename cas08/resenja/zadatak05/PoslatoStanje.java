package cas08.zadatak05;

public class PoslatoStanje implements Stanje {
    @Override
    public void plati(Porudzbina porudzbina) {
        System.out.println("Poslata porudzbina je vec placena!");
    }

    @Override
    public void posalji(Porudzbina porudzbina) {
        System.out.println("Poslata porudzbina je vec poslata!");
    }

    @Override
    public void otkazi(Porudzbina porudzbina) {
        System.out.println("Poslata porudzbina ne moze da se otkaze!");
    }

    @Override
    public String naziv() {
        return "POSLATA";
    }
}
