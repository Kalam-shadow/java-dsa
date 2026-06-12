package com.example.linky;

public class LinkyDeque<T> extends LinkyQueue<T>{

    public void insertAtFront(T data) {
        Node<T> newNode = new Node<>(data);
        if (front == null) {
            front = rear = newNode;
        } else {
            newNode.next = front;
            front = newNode;
        }
        size++;
    }

    public T removeFromBack() throws LinkyUnderflowException {
        if (rear == null) {
            throw new LinkyUnderflowException("Deque is empty!! Cannot remove from an empty deque.");
        }
        T data = rear.data;
        if (front == rear) {
            front = rear = null;
        } else {
            Node<T> current = front;
            while (current.next != rear) {
                current = current.next;
            }
            rear = current;
            rear.next = null;
        }
        size--;
        return data;
    }

    public void insertAtBack(T data) {
        enqueue(data);
    }

    public T removeFromFront() throws LinkyUnderflowException {
        return dequeue();
    }

}
