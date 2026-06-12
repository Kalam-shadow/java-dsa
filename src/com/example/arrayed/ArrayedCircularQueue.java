package com.example.arrayed;

public class ArrayedCircularQueue extends Arrayed{
    int front = -1;
    int rear = -1;

    ArrayedCircularQueue(int Max) {
        super(Max);
    }

    public void enQueue(int element) throws ArrayedOverflowException {
        if ((rear + 1) % Max == front) {
            throw new ArrayedOverflowException("Queue is full. Cannot add more elements.");
        } else {
            if (front == -1) {
                front = 0; // First element being added
            }
            rear = (rear + 1) % Max;
            array[rear] = element;
            size++;
        }
}

    public int deQueue() throws EmptyArrayException {
        if (rear == -1 || front == -1) {
            throw new EmptyArrayException("Queue is empty. Cannot delete from front.");
            // return -1; // Return -1 to indicate an error
        } else {
            int frontElement = array[front];
            front = (front + 1) % Max;
            size--;
            if((rear + 1) % Max == front || size == 0) { // Queue is now empty
                front = rear = -1; // Reset to empty state
            }
            return frontElement;
        }
    }

    public int peek() throws EmptyArrayException {
        if (rear == -1) {
            throw new EmptyArrayException("Queue is empty. Cannot peek at front.");
        } else {
            return array[front];
        }
    }

    @Override
    public void display() {
        if (rear == -1 || front == -1 || size == 0) {
            System.out.println("Queue is empty.");
        } else {
            System.out.print("Queue elements: ");
            for (int i = front; i != rear; i = (i + 1) % Max) {
                System.out.print(array[i] + " ");
            }
            System.out.println(array[rear]);
        }
    }
}
