package com.example.arrayed;

public class ArrayedDeque extends Arrayed {

    ArrayedDeque(int Max) {
        super(Max);
    }

    public void insertAtFront(int element) throws ArrayedOverflowException {
        super.insertAtFront(element);
    }

    public void enQueue(int element) throws ArrayedOverflowException {
        super.insertAtBack(element);
    }

    public int deQueue() throws EmptyArrayException {
        if (size > 0) {
            int frontElement = array[0];
            for (int i = 0; i < size - 1; i++) {
                array[i] = array[i + 1];
            }
            size--;
            return frontElement;
        } else {
            throw new EmptyArrayException("Deque is empty. Cannot delete from front.");
            // return -1; // Return -1 to indicate an error
        }
    }

    public int deleteFromBack() throws EmptyArrayException {
        if (size > 0) {
            return array[--size];
        } else {
            throw new EmptyArrayException("Deque is empty. Cannot delete from back.");
            // return -1; // Return -1 to indicate an error
        }
    }

}
