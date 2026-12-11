package cas09.zadatak02;

public class Main {

    static void main() {
        Paket<Telefon> paketTelefona = new Paket<>(new Telefon("Samsung Galaxy A57"));
        System.out.println(paketTelefona);

        Paket<Knjiga> paketKnjiga = new Paket<>(new Knjiga("Dervis i smrt"));
        System.out.println(paketKnjiga);

        Knjiga sadrzaj = paketKnjiga.getSadrzaj();
        System.out.println(sadrzaj);
    }
}
