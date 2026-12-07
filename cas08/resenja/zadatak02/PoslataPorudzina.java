package cas08.zadatak02;

public class PoslataPorudzina extends Porudzbina {
    public PoslataPorudzina(int id) {
        super(id);
    }

    @Override
    public Porudzbina plati() {
        System.out.println("Poslata porudzbina je vec placena!");
        return this;
    }

    @Override
    public Porudzbina posalji() {
        System.out.println("Poslata porudzbina je vec poslata!");
        return this;
    }

    @Override
    public String stanje() {
        return "POSLATA";
    }
}
