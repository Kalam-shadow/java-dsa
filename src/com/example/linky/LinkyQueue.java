package com.example.linky;

public class LinkyQueue<T> {
    Node<T> front;
    Node<T> rear;
    long size;

    public LinkyQueue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    public void enqueue(T data) {
        Node<T> newNode = new Node<>(data);
        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

    public T dequeue() throws LinkyUnderflowException {
        if (front == null) {
            throw new LinkyUnderflowException("Queue is empty!! Cannot dequeue from an empty queue.");
        }
        T data = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        size--;
        return data;
    }

    public T peek() throws LinkyUnderflowException {
        if (front == null) {
            throw new LinkyUnderflowException("Queue is empty!! Cannot peek from an empty queue.");
        }
        return front.data;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public long getSize() {
        return size;
    }

    public void display() {
        Node<T> current = front;
        if (current == null) {
            System.out.println("Queue is empty!");
            return;
        }
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }
}
