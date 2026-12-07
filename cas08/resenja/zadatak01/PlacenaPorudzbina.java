package cas08.zadatak01;

public class PlacenaPorudzbina extends Porudzbina {
    public PlacenaPorudzbina(int id) {
        super(id);
    }

    @Override
    public Porudzbina plati() {
        System.out.println("Placena porudzbina je vec placena!");
        return this;
    }

    @Override
    public Porudzbina posalji() {
        System.out.println("Placena porudzbina moze da se posalje!");
        return new PoslataPorudzina(getId());
    }

    @Override
    public String stanje() {
        return "PLACENA";
    }
}
