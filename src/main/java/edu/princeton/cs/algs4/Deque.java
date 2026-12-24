package edu.princeton.cs.algs4;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class Deque<Item> implements Iterable<Item> {

    private Node first;
    private Node last;
    private int n;

    private class Node {
        Item item;
        Node next;
        Node prev;

    }

    // construct an empty deque
    public Deque() {
        this.n = 0;

    }

    // is the deque empty?
    public boolean isEmpty() {
        return n == 0;
    }

    // return the number of items on the deque
    public int size() {
        return n;
    }

    // add the item to the front
    public void addFirst(Item item) {
        if (item == null) throw new IllegalArgumentException("value must be non null");
        if (n == 0) {
            first = new Node();
            first.item = item;
            last = first;

        } else {
            Node oldFirst = first;
            first = new Node();
            first.item = item;
            first.next = oldFirst;
            oldFirst.prev = first;
        }
        n++;


    }

    // add the item to the back
    public void addLast(Item item) {
        if (item == null) throw new IllegalArgumentException("value must be non null");

        if (n == 0) {
            last = new Node();
            last.item = item;
            first = last;

        } else {
            Node oldLast = last;
            last = new Node();
            last.item = item;
            oldLast.next = last;
            last.prev = oldLast;
        }
        n++;
    }

    // remove and return the item from the front
    public Item removeFirst() {

        if (isEmpty()) throw new NoSuchElementException();
        Item i = first.item;
        first = first.next;
        n--;
        return i;
    }

    // remove and return the item from the back
    public Item removeLast() {
        if (isEmpty()) throw new NoSuchElementException();
        Item i = last.item;
        last = last.prev;
        last.next = null;
        n--;
        return i;
    }

    // return an iterator over items in order from front to back
    public Iterator<Item> iterator() {
        return new ListIterator();
    }

    private class ListIterator implements Iterator<Item> {
        private Node current = first;

        public boolean hasNext() {
            return current != null;
        }

        public void remove() {
            throw new UnsupportedOperationException();
        }

        public Item next() {
            if (!hasNext()) throw new NoSuchElementException();
            Item item = current.item;
            current = current.next;
            return item;
        }

    }

    // unit testing (required)
    public static void main(String[] args) {

        // Test constructor, isEmpty, and size
        Deque<Integer> deque = new Deque<>();
        assert deque.isEmpty();
        assert deque.size() == 0;

        // Test addFirst
        deque.addFirst(10);
        assert deque.size() == 1;

        // Test addLast
        deque.addLast(20);
        assert deque.size() == 2;

        // Test removeFirst
        int first = deque.removeFirst();
        assert first == 10;
        assert deque.size() == 1;

        // Test removeLast
        int last = deque.removeLast();
        assert last == 20;
        assert deque.isEmpty();

        deque = new Deque<>();

        deque.addLast(10);
        deque.addLast(20);
        deque.addLast(30);

        Iterator<Integer> iterator = deque.iterator();

        for (int expected : new int[]{10, 20, 30}) {
            assert iterator.hasNext();
            int actual = iterator.next();
            assert actual == expected;
        }

        assert !iterator.hasNext();

        deque = new Deque<>();

        try {
            deque.removeFirst();
            throw new AssertionError("Expected NoSuchElementException");
        } catch (NoSuchElementException e) {
            System.out.println("Exception test passed.");
        }
        System.out.println("All tests passed.");

    }

}
