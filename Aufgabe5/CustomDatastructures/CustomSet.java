package CustomDatastructures;


import java.util.Iterator;
import java.util.NoSuchElementException;

public class CustomSet<E> implements Iterable<E> {

    private Node<E> head;
    private int size;

    // Innerer Knoten der Set-Klasse
    private static class Node<E> {
        E element;
        Node<E> next;

        Node(E element, Node<E> next) {
            this.element = element;
            this.next = next;
        }
    }

    public CustomSet() {
        this.head = null;
        this.size = 0;
    }

    public boolean add(E element) {
        if (contains(element)) {
            return false;
        }
        head = new Node<>(element, head);
        size++;
        return true;
    }

    public boolean remove(E element) {
        Node<E> current = head;
        Node<E> previous = null;

        while (current != null) {
            if (current.element.equals(element)) {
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

    public boolean contains(E element) {
        Node<E> current = head;
        while (current != null) {
            if (current.element.equals(element)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public int size() {
        return size;
    }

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

    @Override
    public Iterator<E> iterator() {
        return new CustomSetIterator<>(head);
    }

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
