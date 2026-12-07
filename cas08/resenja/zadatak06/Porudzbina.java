package cas08.zadatak06;

public class Porudzbina {
    private int id;
    private Stanje stanje;

    public Porudzbina(int id) {
        this.id = id;
        this.stanje = new NovoStanje();
    }

    public void setStanje(Stanje stanje) {
        this.stanje = stanje;
    }

    public void plati() {
        stanje.plati(this);
    }

    public void posalji() {
        stanje.posalji(this);
    }

    public void otkazi() {
        stanje.otkazi(this);
    }

    public void isporuci() {
        stanje.isporuci(this);
    }

    public String stanje() {
        return stanje.naziv();
    }
}
