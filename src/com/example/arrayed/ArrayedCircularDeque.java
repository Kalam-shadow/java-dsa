package com.example.arrayed;

public class ArrayedCircularDeque extends ArrayedCircularQueue{
    ArrayedCircularDeque(int Max) {
        super(Max); // Use the provided maximum size
    }

    @Override
    public void insertAtFront(int element) throws ArrayedOverflowException {
        if ((rear + 1) % Max == front) {
            throw new ArrayedOverflowException("Deque is full. Cannot add more elements.");
        } else {
            if (front == -1 || size == 0) {
                front = 0; // First element being added
                rear = 0; // Set rear to the same position as front
            } else {
                front = (front - 1 + Max) % Max; // Move front backward
            }
            array[front] = element;
            size++;
        }
    }

    public int deleteFromBack() throws EmptyArrayException {
        if (rear == -1 || size == 0) {
            throw new EmptyArrayException("Deque is empty. Cannot delete from back.");
            // return -1; // Return -1 to indicate an error
        } else {
            int rearElement = array[rear];
            rear = (rear - 1 + Max) % Max; // Move rear backward
            size--;
            if((rear + 1) % Max == front || size == 0) { // Deque is now empty
                front = rear = -1; // Reset to empty state
            }
            return rearElement;
        }
    }

}
