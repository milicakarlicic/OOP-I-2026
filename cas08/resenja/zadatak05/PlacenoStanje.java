package cas08.zadatak05;

public class PlacenoStanje implements Stanje {
    @Override
    public void plati(Porudzbina porudzbina) {
        System.out.println("Placena p je vec placena!");
    }

    @Override
    public void posalji(Porudzbina porudzbina) {
        System.out.println("Placena porudzbina moze da se posalje!");
        porudzbina.setStanje(new PoslatoStanje());
    }

    @Override
    public void otkazi(Porudzbina porudzbina) {
        System.out.println("Placena porudzbina moze da se otkaze!");
        porudzbina.setStanje(new OtkazanoStanje());
    }

    @Override
    public String naziv() {
        return "POSLATA";
    }
}
