import java.util.Iterator;
import java.util.NoSuchElementException;

public class Queue<Item> implements Iterable<Item> {
    private Item[] a;
    private int n;
    private int head;
    private int tail;

    @SuppressWarnings("unchecked")
    public Queue() {
        a = (Item[]) new Object[2];
        n = 0;
        head = 0;
        tail = 0;
    }

    public boolean isEmpty() {
        return n == 0;
    }

    public int size() {
        return n;
    }

    public void enqueue(Item item) {
        if (item == null) throw new IllegalArgumentException("item must not be null");
        if (n == a.length) resize(a.length * 2);
        a[tail] = item;
        tail = (tail + 1) % a.length;
        n++;
    }

    public Item dequeue() {
        if (isEmpty()) throw new NoSuchElementException("queue is empty");
        Item item = a[head];
        a[head] = null;
        head = (head + 1) % a.length;
        n--;
        if (n > 0 && n == a.length / 4) resize(a.length / 2);
        return item;
    }

    @SuppressWarnings("unchecked")
    private void resize(int capacity) {
        if (capacity < 2) capacity = 2;
        Item[] b = (Item[]) new Object[capacity];
        for (int i = 0; i < n; i++) {
            b[i] = a[(head + i) % a.length];
        }
        a = b;
        head = 0;
        tail = n;
    }

    @Override
    public Iterator<Item> iterator() {
        return new Iterator<Item>() {
            private int i = 0;

            @Override
            public boolean hasNext() {
                return i < n;
            }

            @Override
            public Item next() {
                if (!hasNext()) throw new NoSuchElementException();
                Item item = a[(head + i) % a.length];
                i++;
                return item;
            }
        };
    }
}
