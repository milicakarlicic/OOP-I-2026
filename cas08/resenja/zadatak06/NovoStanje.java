package cas08.zadatak06;

public class NovoStanje implements Stanje {
    @Override
    public void plati(Porudzbina porudzbina) {
        System.out.println("Nova porudzbina moze da se plati!");
        porudzbina.setStanje(new PlacenoStanje());
    }

    @Override
    public void posalji(Porudzbina porudzbina) {
        System.out.println("Nova porudzbina ne moze da se posalje!");
    }

    @Override
    public void otkazi(Porudzbina porudzbina) {
        System.out.println("Nova porudzbina moze da se otkaze!");
        porudzbina.setStanje(new OtkazanoStanje());
    }

    @Override
    public void isporuci(Porudzbina porudzbina) {
        System.out.println("Nova porudzbina ne moze da se isporuci");
    }

    @Override
    public String naziv() {
        return "NOVA";
    }
}
