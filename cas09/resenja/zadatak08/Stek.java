package cas09.zadatak08;

public interface Stek<T extends Comparable<T>> {
    void push(T element);
    void pop();
    T top();
    boolean empty();
    T max();
}
