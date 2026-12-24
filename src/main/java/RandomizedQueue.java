import edu.princeton.cs.algs4.StdRandom;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class RandomizedQueue<Item> implements Iterable<Item> {
    // initial capacity of underlying resizing array
    private static final int INIT_CAPACITY = 2;

    private Item[] q;       // queue elements
    private int n;          // number of elements on queue

    // construct an empty randomized queue
    public RandomizedQueue() {
        q = (Item[]) new Object[INIT_CAPACITY];
        n = 0;
    }


    // is the randomized queue empty?
    public boolean isEmpty() {
        return n == 0;
    }


    // return the number of items on the randomized queue
    public int size() {
        return n;
    }


    // add the item
    public void enqueue(Item item) {
        if (item == null) throw new IllegalArgumentException();
        if (n == q.length) resize(2 * q.length);
        q[n++] = item;
    }

    // remove and return a random item
    public Item dequeue() {
        if (isEmpty()) throw new NoSuchElementException();
        int s = StdRandom.uniformInt(0, n);
        Item item;
        if (s == n - 1) {
            item = q[s];
            q[s] = null;
        } else {

            item = q[s];
            int last = n - 1;
            q[s] = q[last];
            q[last] = null;

        }
        n--;
        if (n > 0 && n == q.length / 4) resize(q.length / 2);
        return item;
    }

    private void resize(int capacity) {
        Item[] copy = (Item[]) new Object[capacity];
        for (int i = 0; i < n; i++)
            copy[i] = q[i];
        q = copy;
    }

    // return a random item (but do not remove it)
    public Item sample() {
        if (isEmpty()) throw new NoSuchElementException();
        return q[StdRandom.uniformInt(0, n)];
    }

    // return an iterator over items in order from front to back
    public Iterator<Item> iterator() {
        return new RandomizedQueueIterator();
    }

    // return an independent iterator over items in random order
    private class RandomizedQueueIterator implements Iterator<Item> {
        private int i = 0;

        public boolean hasNext() {
            return i < n;
        }

        public void remove() {
            throw new UnsupportedOperationException();
        }

        public Item next() {
            if (!hasNext()) throw new NoSuchElementException();
            return q[i++];
        }

    }

    // unit testing (required)
    public static void main(String[] args) {

        RandomizedQueue<Integer> queue = new RandomizedQueue<>();

        // 1. A new queue is empty. Invalid calls must leave it empty.
        if (!queue.isEmpty() || queue.size() != 0) {
            throw new AssertionError("A new queue should be empty");
        }
        try {
            queue.enqueue(null);
            throw new AssertionError("enqueue(null) should throw IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // Expected for a null item.
        }
        try {
            queue.sample();
            throw new AssertionError("Empty sample() should throw NoSuchElementException");
        } catch (java.util.NoSuchElementException expected) {
            // Expected for an empty queue.
        }
        try {
            queue.dequeue();
            throw new AssertionError("Empty dequeue() should throw NoSuchElementException");
        } catch (java.util.NoSuchElementException expected) {
            // Expected for an empty queue.
        }
        if (!queue.isEmpty() || queue.size() != 0) {
            throw new AssertionError("An invalid call changed the queue");
        }
        System.out.println("PASS  Empty queue and invalid calls");

        // 2. With one item, there is only one possible random choice.
        Integer seven = 7;
        queue.enqueue(seven);
        if (queue.isEmpty() || queue.size() != 1) {
            throw new AssertionError("Expected one item after enqueue(7)");
        }
        if (!seven.equals(queue.sample()) || queue.size() != 1) {
            throw new AssertionError("sample() should return 7 and leave it in the queue");
        }
        if (!seven.equals(queue.dequeue()) || !queue.isEmpty() || queue.size() != 0) {
            throw new AssertionError("dequeue() should return 7 and empty the queue");
        }
        System.out.println("PASS  One item, sample and dequeue");

        // 3. Reuse the empty queue. Equal values count as separate items.
        queue.enqueue(seven);
        queue.enqueue(seven);
        if (queue.size() != 2 || !seven.equals(queue.dequeue()) || queue.size() != 1) {
            throw new AssertionError("Removing one 7 should leave the other 7");
        }
        queue.enqueue(9);
        Integer a = queue.dequeue();
        Integer b = queue.dequeue();
        if (a == null || b == null || !queue.isEmpty() || queue.size() != 0) {
            throw new AssertionError("Expected two items followed by an empty queue");
        }
        if (!(a == 7 && b == 9) && !(a == 9 && b == 7)) {
            throw new AssertionError("Expected 7 and 9 in either order, got " + a + " and " + b);
        }
        System.out.println("PASS  Duplicate values and mixed operations");

        // 4. Grow the queue, then remove all items. Each value should come out once.
        int n = 64;
        for (int i = 0; i < n; i++) {
            queue.enqueue(i);
            if (queue.size() != i + 1 || queue.isEmpty()) {
                throw new AssertionError("Wrong size after adding " + i);
            }
        }
        boolean[] removed = new boolean[n];
        for (int left = n; left > 0; left--) {
            Integer sample = queue.sample();
            if (sample == null || sample < 0 || sample >= n || removed[sample]) {
                throw new AssertionError("sample() returned an unavailable item " + sample);
            }
            if (queue.size() != left) {
                throw new AssertionError("sample() changed the size from " + left);
            }
            Integer item = queue.dequeue();
            if (item == null || item < 0 || item >= n || removed[item]) {
                throw new AssertionError("dequeue() returned an invalid or repeated item " + item);
            }
            removed[item] = true;
            if (queue.size() != left - 1 || queue.isEmpty() != (left == 1)) {
                throw new AssertionError("Expected " + (left - 1) + " items after dequeue()");
            }
        }
        Integer last = 42;
        queue.enqueue(last);
        if (queue.size() != 1 || !last.equals(queue.dequeue()) || !queue.isEmpty()) {
            throw new AssertionError("Could not reuse the queue after draining it");
        }
        System.out.println("PASS  Growth, removal and reuse");
        // 5. Each iterator must visit every value once, in any order.
        java.util.Iterator<Integer> empty = queue.iterator();
        if (empty == null || empty.hasNext()) {
            throw new AssertionError("An empty queue should return an empty iterator");
        }
        for (int i = 0; i < n; i++) {
            queue.enqueue(i);
        }
        java.util.Iterator<Integer> first = queue.iterator();
        java.util.Iterator<Integer> second = queue.iterator();
        boolean[] seenFirst = new boolean[n];
        boolean[] seenSecond = new boolean[n];
        for (int i = 0; i < n; i++) {
            if (!first.hasNext() || !second.hasNext()) {
                throw new AssertionError("An iterator stopped after " + i + " items");
            }
            Integer x = first.next();
            Integer y = second.next();
            if (x == null || x < 0 || x >= n || seenFirst[x]) {
                throw new AssertionError("Invalid or repeated item from first iterator " + x);
            }
            if (y == null || y < 0 || y >= n || seenSecond[y]) {
                throw new AssertionError("Invalid or repeated item from second iterator " + y);
            }
            seenFirst[x] = true;
            seenSecond[y] = true;
        }
        if (first.hasNext() || second.hasNext() || queue.size() != n) {
            throw new AssertionError("An iterator produced extra items or changed the queue size");
        }
        try {
            first.next();
            throw new AssertionError("next() after exhaustion should throw NoSuchElementException");
        } catch (java.util.NoSuchElementException expected) {
            // Expected after the last item.
        }
        try {
            second.remove();
            throw new AssertionError("remove() should throw UnsupportedOperationException");
        } catch (UnsupportedOperationException expected) {
            // Iterators do not support removal.
        }
        System.out.println("PASS  Two iterators and iterator exceptions");
        System.out.println("=================================");
        System.out.println("All RandomizedQueue tests passed.");
    }


}

