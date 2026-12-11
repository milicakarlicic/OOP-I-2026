package cas09.zadatak08;

public class StekPrekoListe<T extends Comparable<T>> implements Stek<T> {
    private static class Cvor<T> {
        private final T vrednost;
        private Cvor<T> sledeci;

        public Cvor(T vrednost) {
            this.vrednost = vrednost;
        }

        @Override
        public String toString() {
            return " " + vrednost + " ";
        }
    }

    private Cvor<T> glava; // null

    @Override
    public void push(T element) {
        Cvor<T> cvor = new Cvor<>(element);
        cvor.sledeci = glava;
        glava = cvor;
    }

    @Override
    public void pop() {
        if (empty()) {
            System.err.println("Stek je prazan!");
            System.exit(1);
        }
        glava = glava.sledeci;
    }

    @Override
    public T top() {
        if (empty()) {
            System.err.println("Stek je prazan!");
            System.exit(1);
        }
        return glava.vrednost;
    }

    @Override
    public boolean empty() {
        return glava == null;
    }

    @Override
    public T max() {
        if (empty()) {
            return null;
        }
        T max = glava.vrednost;
        Cvor<T> pom = glava.sledeci;
        while (pom != null) {
            if (pom.vrednost.compareTo(max) > 0) {
                max = pom.vrednost;
            }
            pom = pom.sledeci;
        }

        return max;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("{");
        Cvor<T> pom = glava;
        while (pom != null) {
            sb.append(pom);
            pom = pom.sledeci;
        }
        sb.append("}");

        return sb.toString();
    }
}
