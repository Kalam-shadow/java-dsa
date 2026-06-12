package com.example.linky;

public class LinkyCircularDeque extends LinkyCircularQueue{

    public void insertAtFront(Integer data) {
        Node<Integer> newNode = new Node<>(data);
        if (front == null) {
            front = rear = newNode;
            rear.next = front; // Point rear to front to make it circular
        } else {
            newNode.next = front; // Point new node to current front
            front = newNode; // Update front to new node
            rear.next = front; // Point rear to new front to maintain circular structure
        }
        size++;
    }

    public Integer removeFromBack() throws LinkyUnderflowException {
        if (rear == null) {
            throw new LinkyUnderflowException("Deque is empty!! Cannot remove from an empty deque.");
        }
        Integer data = rear.data;
        if (front == rear) { // Only one element in the deque
            front = null;
            rear = null;
        } else {
            Node<Integer> current = front;
            while (current.next != rear) {
                current = current.next;
            }
            rear = current; // Update rear to the second last node
            rear.next = front; // Point rear to front to maintain circular structure
        }
        size--;
        return data;
    }

    public void insertAtBack(Integer data) {
        enqueue(data);
    }

    public Integer removeFromFront() throws LinkyUnderflowException {
        return dequeue();
    }
}
