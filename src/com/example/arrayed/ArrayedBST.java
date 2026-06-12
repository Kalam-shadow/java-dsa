package com.example.arrayed;

public class ArrayedBST {
    private int[] array;    
    private int size;
    private final int Max;

    public ArrayedBST(int Max) {
        this.Max = Max;
        this.array = new int[Max];
        this.size = 0;
    }
    //Insert an element into the Binary Search Tree
    public void insert(int element) throws ArrayedOverflowException {
        if (size >= Max) {
            throw new ArrayedOverflowException("Tree is full");
        }
        array[size++] = element;
        int currentIndex = size - 1;
        while (currentIndex > 0) {
            int parentIndex = (currentIndex - 1) / 2;
            if (array[currentIndex] < array[parentIndex]) {
                int temp = array[currentIndex];
                array[currentIndex] = array[parentIndex];
                array[parentIndex] = temp;
                currentIndex = parentIndex;
            } else {
                break;
            }
        }
    }
}
