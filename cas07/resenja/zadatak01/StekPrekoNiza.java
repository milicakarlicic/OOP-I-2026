package caso07.zadatak01;

import java.util.Arrays;

public class StekPrekoNiza implements Stek {
    private int[] elementi;
    private int velicina;
    private int kapacitet;

    private static final int INICIJALNI_KAPACITET = 3;

    public StekPrekoNiza() {
        elementi = new int[INICIJALNI_KAPACITET];
        velicina = 0;
        kapacitet = INICIJALNI_KAPACITET;
    }

    @Override
    public void push(int element) {
        if (kapacitet == velicina) {
            kapacitet *= 2;
            elementi = Arrays.copyOf(elementi, kapacitet);
        }
        elementi[velicina++] = element;
    }

    @Override
    public void pop() {
        if (empty()) {
            System.err.println("Stek je prazan!");
            System.exit(1);
        }
        velicina--;
    }

    @Override
    public int top() {
        if (empty()) {
            System.err.println("Stek je prazan!");
            System.exit(1);
        }
        return elementi[velicina - 1];
    }

    @Override
    public boolean empty() {
        return velicina == 0;
    }

    @Override
    public void show() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("[ ");
        for (int i = 0; i < velicina; i++) {
            sb.append(elementi[i]).append(" ");
        }
        sb.append("]");

        return sb.toString();
    }
}
