package com.example.sort;

public class ArrayedHeapSort {

    private static void swap(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
    public static void heapSort(int[] array, boolean ascending) {
        int n = array.length;
        // Build a maxheap
        for (int i = n / 2 - 1; i >= 0; i--) {
            if (ascending) {
                heapifyMax(array, n, i);
            } else {
                heapifyMin(array, n, i);
            }
        }
        // One by one extract elements from heap
        for (int i = n - 1; i > 0; i--) {
            swap(array, 0, i);
            if (ascending) {
                heapifyMax(array, i, 0);
            } else {
                heapifyMin(array, i, 0);
            }
        }
    }

    // To heapify a subtree rooted with node i which is an index in array[].
    // n is the size of heap
    // heap type: max-heap
    private static void heapifyMax(int[] array, int n, int idx) {
        int largest = idx;
        int left = 2 * idx + 1;
        int right = 2 * idx + 2;

        if (left < n && array[left] > array[largest]) {
            largest = left;
        }
        if (right < n && array[right] > array[largest]) {
            largest = right;
        }
        if (largest != idx) {
            swap(array, idx, largest);
            heapifyMax(array, n, largest);
        }
    }

    private static void heapifyMin(int[] array, int n, int idx) {
        int smallest = idx;
        int left = 2 * idx + 1;
        int right = 2 * idx + 2;

        if (left < n && array[left] < array[smallest]) {
            smallest = left;
        }
        if (right < n && array[right] < array[smallest]) {
            smallest = right;
        }
        if (smallest != idx) {
            swap(array, idx, smallest);
            heapifyMin(array, n, smallest);
        }
    }
}
