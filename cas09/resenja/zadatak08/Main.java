package cas09.zadatak08;

public class Main {

    static void main() {
        Stek<Integer> stek = new StekPrekoListe<>();

        stek.push(10);

        stek.push(101);
        stek.push(-3);

        stek.push(1);
        stek.push(2);
        stek.push(3);
        System.out.println(stek);
        System.out.println("Vrh steka: " + stek.top());
        stek.pop();
        System.out.println("Nakon pop: " + stek);

        System.out.println("Maksimum steka: " + stek.max());
    }
}
