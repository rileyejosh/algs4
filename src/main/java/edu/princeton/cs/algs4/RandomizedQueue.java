package edu.princeton.cs.algs4;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class RandomizedQueue<Item> implements Iterable<Item> {
    // initial capacity of underlying resizing array
    private static final int INIT_CAPACITY = 8;

    private final Item[] q;       // queue elements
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
        q[n++] = item;
    }

    // remove and return a random item
    public Item dequeue() {
        
        return null;
    }

    // return a random item (but do not remove it)
    public Item sample() {
        return null;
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
            return q[--i];
        }

    }


    // unit testing (required)
    public static void main(String[] args) {

    }
}
