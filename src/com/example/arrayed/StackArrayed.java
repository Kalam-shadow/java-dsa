package com.example.arrayed;

public class StackArrayed extends Arrayed {

    StackArrayed(int Max) {
        super(Max);
    }

    public void push(int element) throws ArrayedOverflowException {
        add(element);
    }

    public int pop() throws EmptyArrayException{
        if (size > 0) {
            return array[--size];
        } else {
            // System.out.println("Stack is empty. Cannot pop element.");
            throw new EmptyArrayException("Stack is empty. Cannot pop element.");
        }
    }

    public int peek() throws EmptyArrayException {
        if (size > 0) {
            return array[size - 1];
        } else {
            // System.out.println("Stack is empty. Cannot peek element.");
            throw new EmptyArrayException("Stack is empty. Cannot peek element.");
        }
    }
}
