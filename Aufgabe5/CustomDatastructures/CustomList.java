package CustomDatastructures;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Eine benutzerdefinierte Liste, die grundlegende Operationen für die Verwaltung einer Liste von Elementen bereitstellt.
 * <p>
 * Invarianten: Die Liste enthält eine Sammlung von Elementen in einer bestimmten Reihenfolge.
 * <p>
 * Methoden:
 * - add(E e): Fügt ein Element zur Liste hinzu.
 * - remove(E e): Entfernt das erste Vorkommen eines Elements aus der Liste.
 * - contains(E e): Überprüft, ob ein Element in der Liste enthalten ist.
 * - iterator(): Gibt einen Iterator zurück, um über die Elemente der Liste zu iterieren.
 * - size(): Gibt die Anzahl der Elemente in der Liste zurück.
 * - isEmpty(): Überprüft, ob die Liste leer ist.
 */
public class CustomList<E> implements Iterable<E> {

    private Node<E> head;
    private int size;


    private static class Node<E> {
        E value;
        Node<E> next;

        Node(E value, Node<E> next) {
            this.value = value;
            this.next = next;
        }
    }


    public CustomList() {
        this.head = null;
        this.size = 0;
    }


    public void add(E value) {
        head = new Node<>(value, head);
        size++;

    }


    public boolean remove(E value) {
        Node<E> current = head;
        Node<E> previous = null;

        while (current != null) {
            if (current.value.equals(value)) {
                if (previous == null) {
                    head = current.next;
                } else {
                    previous.next = current.next;
                }
                size--;
                return true;
            }
            previous = current;
            current = current.next;
        }
        return false;
    }


    public boolean contains(E value) {
        for (E element : this) {
            if (element.equals(value)) {
                return true;
            }
        }
        return false;
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (E element : this) {
            if (sb.length() > 1) {
                sb.append(", ");
            }
            sb.append(element);
        }
        sb.append("]");
        return sb.toString();
    }


    @Override
    public Iterator<E> iterator() {
        return new CustomListIterator<>(head);
    }


    private static class CustomListIterator<E> implements Iterator<E> {
        private Node<E> current;

        CustomListIterator(Node<E> head) {
            this.current = head;
        }

        @Override
        public boolean hasNext() {
            return current != null;
        }

        @Override
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            E value = current.value;
            current = current.next;
            return value;
        }
    }
}
