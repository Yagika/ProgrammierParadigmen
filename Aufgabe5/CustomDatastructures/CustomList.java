package CustomDatastructures;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class CustomList<E> implements Iterable<E> {

    private Node<E> head; // Referenz auf den ersten Knoten
    private int size;     // Größe der Liste

    // Innerer Knoten der Liste
    private static class Node<E> {
        E value;
        Node<E> next;

        Node(E value, Node<E> next) {
            this.value = value;
            this.next = next;
        }
    }

    // Konstruktor: Erstellt eine leere Liste
    public CustomList() {
        this.head = null;
        this.size = 0;
    }

    // Fügt ein Element an den Anfang der Liste hinzu
    public void add(E value) {
        head = new Node<>(value, head);
        size++;

    }

    // Entfernt ein Element aus der Liste
    public boolean remove(E value) {
        Node<E> current = head;
        Node<E> previous = null;

        while (current != null) {
            if (current.value.equals(value)) {
                if (previous == null) { // Entfernen des Kopfes
                    head = current.next;
                } else { // Entfernen eines inneren oder des letzten Knotens
                    previous.next = current.next;
                }
                size--;
                return true;
            }
            previous = current;
            current = current.next;
        }
        return false; // Element wurde nicht gefunden
    }

    // Prüft, ob ein Element in der Liste enthalten ist
    public boolean contains(E value) {
        for (E element : this) {
            if (element.equals(value)) {
                return true;
            }
        }
        return false;
    }


    // Gibt die Liste als lesbaren String zurück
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

    // Gibt einen Iterator für die Liste zurück
    @Override
    public Iterator<E> iterator() {
        return new CustomListIterator<>(head);
    }

    // Implementierung des Iterators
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
