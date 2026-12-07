package cas08.zadatak05;

public class OtkazanoStanje implements Stanje {
    @Override
    public void plati(Porudzbina porudzbina) {
        System.out.println("Otkazana porudzbina ne moze da se plati!");
    }

    @Override
    public void posalji(Porudzbina porudzbina) {
        System.out.println("Otkazana porudzbina ne moze da se posalje!");
    }

    @Override
    public void otkazi(Porudzbina porudzbina) {
        System.out.println("Otkazana porudzbina ne moze da se otkaze!");
    }

    @Override
    public String naziv() {
        return "OTKAZANA";
    }
}
