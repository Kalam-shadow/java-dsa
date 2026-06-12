package com.example.arrayed;

public class ArrayedStack {
    private int[] stack;
    private int top;
    private int Max;

    public ArrayedStack(int size) {
        this.Max = size;
        this.stack = new int[Max];
        this.top = -1;
    }

    public void push(int data) {
        if (top == Max - 1) {
            System.out.println("Stack Overflow");
            return;
        }
        stack[++top] = data;
    }

    public int pop() {
        if (top == -1) {
            System.out.println("Stack Underflow");
            return -1;
        }
        int data = stack[top--];
        return data;
    }

    public int peek() {
        if (top == -1) {
            System.out.println("Stack is empty");
            return -1;
        }
        return stack[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

}
