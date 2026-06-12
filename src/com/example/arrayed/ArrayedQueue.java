package com.example.arrayed;

public class ArrayedQueue {
    private int[] queue;
    private int front;
    private int rear;
    private int size;
    private int Max;

    public ArrayedQueue(int size) {
        this.Max = size;
        this.queue = new int[Max];
        this.front = 0;
        this.rear = -1;
        this.size = 0;
    }

    public void enQueue(int data) {
        if (size == Max || rear == Max - 1) {
            System.out.println("Queue Overflow");
            return;
        }
        queue[++rear] = data;
        size++;
    }

    public int deQueue() {
        if (size == 0 || front > rear) {
            System.out.println("Queue Underflow");
            return -1; // Return -1 to indicate an error
        }
        int data = queue[front];
        front++; 
        size--;
        return data;
    }

    public boolean isEmpty() {
        return size == 0;
    }

}
