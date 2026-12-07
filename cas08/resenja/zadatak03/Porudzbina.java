package cas08.zadatak03;

public class Porudzbina {
    private int id;
    private Stanje stanje;

    public Porudzbina(int id) {
        this.id = id;
        this.stanje = Stanje.NOVA;
    }

    public void plati() {
        if (stanje == Stanje.NOVA) {
            System.out.println("Nova porudzbina moze da se plati!");
        } else {
            System.out.println("Porudzbina ne moze da se plati!");
        }
    }

    public void posalji() {
        if (stanje == Stanje.PLACENA) {
            System.out.println("Placena porudzbina moze da se posalje!");
        } else {
            System.out.println("Porudzbina ne moze da se posalje!");
        }
    }

    public void otkazi() {
        if (stanje == Stanje.NOVA || stanje == Stanje.PLACENA) {
            System.out.println("Porudzbina moze da se otkaze!");
        } else {
            System.out.println("Porudzbina ne moze da se otkaze!");
        }
    }

    public String stanje() {
        return stanje.name();
    }
}
