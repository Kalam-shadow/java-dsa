package com.example.linky;

public class LinkyCircularQueue extends LinkyQueue<Integer> {
    
    public LinkyCircularQueue() {
        super();
    }

    @Override
    public void enqueue(Integer data) {
        Node<Integer> newNode = new Node<>(data);
        if (rear == null) {
            front = newNode;
            rear = newNode;
            rear.next = front; // Point rear to front to make it circular
        } else {
            rear.next = newNode; // Point current rear to new node
            rear = newNode; // Update rear to new node
            rear.next = front; // Point rear to front to maintain circular structure
        }
        size++;
    }

    @Override
    public Integer dequeue() throws LinkyUnderflowException {
        if (front == null) {
            throw new LinkyUnderflowException("Queue is empty!! Cannot dequeue from an empty queue.");
        }
        Integer data = front.data;
        if (front == rear) { // Only one element in the queue
            front = null;
            rear = null;
        } else {
            front = front.next; // Move front to the next node
            rear.next = front; // Update rear to point to new front
        }
        size--;
        return data;
    }

    @Override
    public void display() {
        if (front == null) {
            System.out.println("Queue is empty!");
            return;
        }
        Node<Integer> current = front;
        do {
            System.out.print(current.data + " ");
            current = current.next;
        } while (current != front); // Loop until we come back to the front
        System.out.println();
    }

}
