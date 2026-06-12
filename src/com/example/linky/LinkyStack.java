package com.example.linky;

public class LinkyStack<T> {
    Node<T> top;
    long size;

    public LinkyStack() {
        this.top = null;
        this.size = 0;
    }

    public void push(T data) {
        Node<T> newNode = new Node<>(data);
        newNode.next = top;
        top = newNode;
        size++;
    }

    public T pop() throws LinkyUnderflowException {
        if (top == null) {
            throw new LinkyUnderflowException("Stack is empty!! Cannot pop from an empty stack.");
        }
        T data = top.data;
        top = top.next;
        size--;
        return data;
    }

    public T peek() throws LinkyUnderflowException {
        if (top == null) {
            throw new LinkyUnderflowException("Stack is empty!! Cannot peek from an empty stack.");
        }
        return top.data;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public long getSize() {
        return size;
    }
}
