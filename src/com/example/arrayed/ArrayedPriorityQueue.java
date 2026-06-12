package com.example.arrayed;

public class ArrayedPriorityQueue extends Arrayed {
    // mode 0 for max priority, mode 1 for min priority
    final int mode;

    ArrayedPriorityQueue(int Max, int mode) {
        super(Max);
        this.mode = mode;
    }

    @Override
    public void add(int element) throws ArrayedOverflowException {
        if (size < Max) {
            // int i = size - 1;
            // if (mode == 0) {
            // while (i >= 0 && array[i] > element) {
            // array[i + 1] = array[i];
            // i--;
            // }
            // } else {
            // while (i >= 0 && array[i] < element) {
            // array[i + 1] = array[i];
            // i--;
            // }
            // }
            // array[i + 1] = element;
            // size++;

            int i = size;
            array[size] = element;
            size++;
            // heap methodology
            if (mode == 0) {
                // max-heap: add at end, then sift up
                while (i > 0) {
                    int parent = (i - 1) / 2;
                    if (array[parent] >= array[i])
                        break;
                    int tmp = array[i];
                    array[i] = array[parent];
                    array[parent] = tmp;
                    i = parent;
                }
            } else {
                // min-priority: add at end, then sift up
                while (i > 0) {
                    int parent = (i - 1) / 2;
                    if (array[parent] <= array[i])
                        break;
                    int tmp = array[i];
                    array[i] = array[parent];
                    array[parent] = tmp;
                    i = parent;
                }
            }
        } else {
            throw new ArrayedOverflowException("Array is full. Cannot add more elements.");
        }
    }

    public void remove() {
        if (size > 0) {
            // if(mode == 0) {
            //  System.out.println("Removed element: " + array[0]);
            //  for (int i = 1; i < size; i++) {
            //  array[i - 1] = array[i];
            // }
            // }else {
            //     // min-priority: remove last element (as before) but keep behavior consistent
            //     System.out.println("Removed element: " + array[size - 1]);
            //     size--;
            // }
            if (mode == 0) {
                // max-heap: remove root, replace with last and sift down
                int removed = array[0];
                array[0] = array[size - 1];
                size--;
                // sift down from root
                int i = 0;
                while (true) {
                    int left = 2 * i + 1;
                    int right = 2 * i + 2;
                    int largest = i;
                    if (left < size && array[left] > array[largest])
                        largest = left;
                    if (right < size && array[right] > array[largest])
                        largest = right;
                    if (largest == i)
                        break;
                    int tmp = array[i];
                    array[i] = array[largest];
                    array[largest] = tmp;
                    i = largest;
                }
                System.out.println("Removed element: " + removed);
            } else {
                // min-priority: remove last element 
                int removed = array[0];
                array[0] = array[size - 1];
                size--;
                // sift down from root
                int i = 0;  
                while (true) {
                    int left = 2 * i + 1;
                    int right = 2 * i + 2;
                    int smallest = i;
                    if (left < size && array[left] < array[smallest])
                        smallest = left;
                    if (right < size && array[right] < array[smallest])
                        smallest = right;
                    if (smallest == i)
                        break;
                    int tmp = array[i];
                    array[i] = array[smallest];
                    array[smallest] = tmp;
                    i = smallest;
                }
                System.out.println("Removed element: " + removed);
            }
        } else {
            System.out.println("Array is empty. Cannot remove elements.");
        }
    }

}
