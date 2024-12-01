package CustomDatastructures;


import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Eine benutzerdefinierte Map, die eine Zuordnung von Schlüsseln zu Werten verwaltet.
 * <p>
 * Invarianten:
 * - Jeder Schlüssel ist eindeutig und ist mit genau einem Wert verknüpft.
 * - Die Map unterstützt grundlegende Operationen wie Einfügen, Abrufen und Entfernen von Schlüssel-Wert-Paaren.
 * <p>
 * Methoden:
 * - put(K key, V value): Fügt ein Schlüssel-Wert-Paar in die Map ein oder aktualisiert den Wert, falls der Schlüssel bereits existiert.
 * - get(K key): Gibt den Wert für den angegebenen Schlüssel zurück oder null, wenn der Schlüssel nicht existiert.
 * - toString(): Gibt eine String-Darstellung der Map zurück.
 * - iterator(): Gibt einen Iterator zurück, um über die Schlüssel-Wert-Paare in der Map zu iterieren.
 */
public class CustomMap<K, V> implements Iterable<CustomMap.Entry<K, V>> {

    private Node<K, V> head;
    private int size;

    private static class Node<K, V> {
        K key;
        V value;
        Node<K, V> next;

        Node(K key, V value, Node<K, V> next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    public CustomMap() {
        this.head = null;
        this.size = 0;
    }

    public void put(K key, V value) {
        if (head == null) {
            head = new Node<>(key, value, null);
            size++;
            return;
        }

        Node<K, V> current = head;
        while (current != null) {
            if (current.key.equals(key)) {
                current.value = value;
                return;
            }
            if (current.next == null) {
                break;
            }
            current = current.next;
        }


        current.next = new Node<>(key, value, null);
        size++;
    }

    public V get(K key) {
        Node<K, V> current = head;
        while (current != null) {
            if (current.key.equals(key)) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("{");
        Node<K, V> current = head;
        while (current != null) {
            sb.append(current.key).append("=").append(current.value);
            current = current.next;
            if (current != null) {
                sb.append(", ");
            }
        }
        sb.append("}");
        return sb.toString();
    }

    @Override
    public Iterator<Entry<K, V>> iterator() {
        return new CustomMapIterator<>(head);
    }

    private static class CustomMapIterator<K, V> implements Iterator<Entry<K, V>> {
        private Node<K, V> current;

        CustomMapIterator(Node<K, V> head) {
            this.current = head;
        }

        @Override
        public boolean hasNext() {
            return current != null;
        }

        @Override
        public Entry<K, V> next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Entry<K, V> entry = new Entry<>(current.key, current.value);
            current = current.next;
            return entry;
        }
    }

    public static class Entry<K, V> {
        K key;
        V value;

        public Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }

        @Override
        public String toString() {
            return key + "=" + value;
        }
    }
}

