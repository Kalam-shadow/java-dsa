package com.example.linky;

public class DoubleLinkyList<T> extends SingleLinkyList<T> {
    Node<T> head;
    Node<T> tail;
    long size;

    public DoubleLinkyList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    @Override
    public void add(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
    }

    public void insertAtBack(T data) {
        add(data);
    }

    @Override
    public void insertAtFront(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        size++;
    }

    @Override
    public void insertAtPosition(T data, long position) throws InvalidPositionException {
        if (position < 1 || position > size + 1) {
            throw new InvalidPositionException("Invalid position!! Position should be between 1 and " + (size + 1));
        }
        if (position == 1) {
            insertAtFront(data);
            return;
        }
        if (position == size + 1) {
            insertAtBack(data);
            return;
        }
        Node<T> newNode = new Node<>(data);
        Node<T> current = head;
        for (long i = 1; i < position - 1; i++) {
            current = current.next;
        }
        newNode.next = current.next;
        newNode.prev = current;
        current.next.prev = newNode;
        current.next = newNode;
        size++;
    }
}
