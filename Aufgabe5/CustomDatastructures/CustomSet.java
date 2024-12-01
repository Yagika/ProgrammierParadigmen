package CustomDatastructures;


import java.util.Iterator;
import java.util.NoSuchElementException;

public class CustomSet<E> implements Iterable<E> {

    private Node<E> head; // Referenz auf den ersten Knoten
    private int size;     // Größe des Sets

    // Innerer Knoten der Set-Klasse
    private static class Node<E> {
        E element;
        Node<E> next;

        Node(E element, Node<E> next) {
            this.element = element;
            this.next = next;
        }
    }

    // Konstruktor: Erstellt ein leeres Set
    public CustomSet() {
        this.head = null;
        this.size = 0;
    }

    // Fügt ein Element hinzu, wenn es noch nicht im Set enthalten ist
    public boolean add(E element) {
        if (contains(element)) {
            return false; // Element bereits vorhanden, also nicht hinzufügen
        }
        head = new Node<>(element, head); // Neuen Knoten am Kopf hinzufügen
        size++;
        return true; // Element erfolgreich hinzugefügt
    }

    // Entfernt ein Element aus dem Set
    public boolean remove(E element) {
        Node<E> current = head;
        Node<E> previous = null;

        while (current != null) {
            if (current.element.equals(element)) {
                if (previous == null) { // Entfernen des Kopfes
                    head = current.next;
                } else { // Entfernen eines inneren Knotens
                    previous.next = current.next;
                }
                size--;
                return true; // Erfolgreich entfernt
            }
            previous = current;
            current = current.next;
        }
        return false; // Element nicht gefunden
    }

    // Prüft, ob das Set ein bestimmtes Element enthält
    public boolean contains(E element) {
        Node<E> current = head;
        while (current != null) {
            if (current.element.equals(element)) {
                return true; // Element gefunden
            }
            current = current.next;
        }
        return false; // Element nicht gefunden
    }

    // Gibt die Größe des Sets zurück
    public int size() {
        return size;
    }

    // Gibt das Set als lesbaren String zurück
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("{");
        Node<E> current = head;
        while (current != null) {
            sb.append(current.element);
            current = current.next;
            if (current != null) {
                sb.append(", ");
            }
        }
        sb.append("}");
        return sb.toString();
    }

    // Gibt einen Iterator für das Set zurück
    @Override
    public Iterator<E> iterator() {
        return new CustomSetIterator<>(head);
    }

    // Innerer Iterator für das Set
    private static class CustomSetIterator<E> implements Iterator<E> {
        private Node<E> current;

        CustomSetIterator(Node<E> head) {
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
            E element = current.element;
            current = current.next;
            return element;
        }
    }
}
