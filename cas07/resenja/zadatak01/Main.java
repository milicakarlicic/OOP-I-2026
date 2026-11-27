package caso07.zadatak01;

public class Main {

    static void main() {
        Stek s = new StekPrekoNiza();

        s.push(2);
        s.push(-3);
        s.push(4);
        s.push(5);
        s.push(100);

        s.show();

        System.out.println("Na vrhu steka: " + s.top());

        s.pop();
        System.out.print("Nakon uklanjanja elementa sa vrha: ");
        s.show();
    }

}
