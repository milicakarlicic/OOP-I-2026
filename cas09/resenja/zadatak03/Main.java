package cas09.zadatak03;

public class Main {

    static void main() {
        Paket<String> garderoba1 = new Paket<>("jakna");
        Paket<String> garderoba2 = new Paket<>("pantalone");

        System.out.println("Pre prebacivanja:");
        System.out.println(garderoba1);
        System.out.println(garderoba2);

        RadSaPaketima.prebaciSadrzaj(garderoba1, garderoba2);

        System.out.println("===========================");
        System.out.println("Nakon prebacivanja: ");
        System.out.println(garderoba1);
        System.out.println(garderoba2);

//        Paket<Telefon> telefoni1 = new Paket<>(new Telefon("SG"));
//        Paket<Telefon> telefoni2 = new Paket<>(new Telefon("Iph"));
//
//        System.out.println(telefoni1);
//        System.out.println(telefoni2);
//
//        RadSaPaketima.prebaciSadrzaj(telefoni1, telefoni2);
//        System.out.println("===========================");
//
//        System.out.println(telefoni1);
//        System.out.println(telefoni2);
    }
}
