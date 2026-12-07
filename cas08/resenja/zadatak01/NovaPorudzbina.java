package cas08.zadatak01;

public class NovaPorudzbina extends Porudzbina {
    public NovaPorudzbina(int id) {
        super(id);
    }

    @Override
    public Porudzbina plati() {
        System.out.println("Nova porudzbina moze da se plati!");
        return new PlacenaPorudzbina(getId());
    }

    @Override
    public Porudzbina posalji() {
        System.out.println("Nova porudzbina prvo mora da se plati da bi " +
                "se poslala!");
        return this;
    }

    @Override
    public String stanje() {
        return "NOVA";
    }
}
