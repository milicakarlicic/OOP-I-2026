package cas08.zadatak02;

public abstract class Porudzbina {
    private int id;

    public Porudzbina(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public abstract Porudzbina plati();

    public abstract Porudzbina posalji();

    public abstract String stanje();
}
