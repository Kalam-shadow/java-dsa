package com.example.arrayed;

public class Arrayed {

    int size = 0;
    final int Max;
    int[] array;
    
    Arrayed(int Max) {
        this.Max = Max;
        this.array = new int[Max];
    }

    public void add(int element) throws ArrayedOverflowException {
        if (size < Max) {
            array[size] = element;
            size++;
        } else {
            throw new ArrayedOverflowException("Array is full. Cannot add more elements.");
        }
    }

    public void insertAtFront(int element) throws ArrayedOverflowException {
        if (size < Max) {
            for (int i = size; i > 0; i--) {
                array[i] = array[i - 1];
            }
            array[0] = element;
            size++;
        } else {
            throw new ArrayedOverflowException("Array is full. Cannot insert element at front.");
            // System.out.println("Array is full. Cannot insert element at front.");
        }
    }

    public void insertAtBack(int element) throws ArrayedOverflowException {
        add(element);
    }

    public void insertAtIndex(int element, int Index) throws ArrayedOverflowException {
        if (Index < 0 || Index > size) {
            System.out.println("Invalid position.");
            return;
        }
        if (size < Max && Index == 0) {
            insertAtFront(element);
            return;
        }
        if (Index == size) {
            insertAtBack(element);
            return;
        }
        if (size < Max) {
            for (int i = size; i > Index; i--) {
                array[i] = array[i - 1];
            }
            array[Index] = element;
            size++;
        } else {
            System.out.println("Array is full.");
        }
    }

    public void deleteAtIndex(int Index) {
        if (Index < 0 || Index >= size) {
            System.out.println("Invalid position.");
            return;
        }
        for (int i = Index; i < size - 1; i++) {
            array[i] = array[i + 1];
        }
        size--;
    }


    public void rotateRight() {
        if (size > 1) {
            int lastElement = array[size - 1];
            for (int i = size - 1; i > 0; i--) {
                array[i] = array[i - 1];
            }
            array[0] = lastElement;
        } else {
            System.out.println("Array is too small to rotate.");
        }
    }

    public void rotateRight(int times) {
        for (int i = 0; i < times; i++) {
            rotateRight();
        }
    }

    public boolean isEmpty() {
        if (size == 0) {
            //System.out.println("Array is empty.");
            return true;
        } else {
            //System.out.println("Array is not empty.");
            return false;
        }
    }
    public void display() {
        System.out.println("Array elements:");
        for (int i = 0; i < size; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }

}
