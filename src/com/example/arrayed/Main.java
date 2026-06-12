package com.example.arrayed;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
       
        while (true) {
            int choice = 0;
            System.out.println("Welcome to Data Structures");
            System.out.println(
                    """
                            1. Arrayed
                            2. Stack
                            3. Circular Queue
                            4. Deque
                            5. Circular Deque
                            6. Exit
                                    """);
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1 -> {
                    System.out.print("Enter the maximum size of the array: ");
                    int max = sc.nextInt();
                    Arrayed arrayed = new Arrayed(max);
                    arrayed:
                    while (true) {
                        System.out.println("Arrayed Operations:");
                        System.out.println(
                                """
                                        1. Add element
                                        2. Insert at front
                                        3. Insert at back
                                        4. Insert at index
                                        5. Display
                                        6. Rotate right
                                        7. Exit
                                                """);
                        System.out.print("Enter your choice: ");
                        int arrayChoice = sc.nextInt();
                        switch (arrayChoice) {
                            case 1 -> {
                                System.out.print("Enter element to add: ");
                                int element = sc.nextInt();
                                try{
                                    arrayed.add(element);
                                } catch (ArrayedOverflowException e) {
                                    System.out.println(e.getMessage());
                                }
                            }
                            case 2 -> {
                                System.out.print("Enter element to insert at front: ");
                                int element = sc.nextInt();
                                try{
                                    arrayed.insertAtFront(element);
                                } catch (ArrayedOverflowException e) {
                                    System.out.println(e.getMessage());
                                }
                            }
                            case 3 -> {
                                System.out.print("Enter element to insert at back: ");
                                int element = sc.nextInt();
                                try{
                                    arrayed.insertAtBack(element);
                                } catch (ArrayedOverflowException e) {
                                    System.out.println(e.getMessage());
                                }
                            }
                            case 4 -> {
                                System.out.print("Enter element to insert: ");
                                int element = sc.nextInt();
                                System.out.print("Enter index to insert at: ");
                                int index = sc.nextInt();
                                try {
                                    arrayed.insertAtIndex(element, index);
                                } catch (ArrayedOverflowException e) {
                                    System.out.println(e.getMessage());
                                }
                            }
                            case 5 -> arrayed.display();
                            case 6 -> arrayed.rotateRight();
                            case 7 -> {
                                System.out.println("Exiting Arrayed operations...");
                                break arrayed;
                            }
                            default -> System.out.println("Invalid choice. Please try again.");
                        }
                        
                    }
                }
                case 2 -> {
                    System.out.print("Enter the maximum size of the stack: ");
                    int max = sc.nextInt();
                    StackArrayed stackArrayed = new StackArrayed(max);
                    stack:
                    while (true) {
                        System.out.println("StackArrayed Operations:");
                        System.out.println(
                                """
                                        1. Push element
                                        2. Pop element
                                        3. Peek element
                                        4. Display
                                        5. Exit
                                                """);
                        System.out.print("Enter your choice: ");
                        int stackChoice = sc.nextInt();
                        switch (stackChoice) {
                            case 1 -> {
                                System.out.print("Enter element to push: ");
                                int element = sc.nextInt();
                                try {
                                    stackArrayed.push(element);
                                } catch (ArrayedOverflowException e) {
                                    System.out.println(e.getMessage());
                                }
                                break;
                            }
                            case 2 -> {
                                try {
                                    int poppedElement = stackArrayed.pop();
                                    System.out.println("Popped element: " + poppedElement);
                                } catch (EmptyArrayException e) {
                                    System.out.println(e.getMessage());
                                }
                                break;
                            }
                            case 3 -> {
                                try {
                                    int peekedElement = stackArrayed.peek();
                                    System.out.println("Peeked element: " + peekedElement);
                                } catch (EmptyArrayException e) {
                                    System.out.println(e.getMessage());
                                }
                            }
                            case 4 -> stackArrayed.display();
                            case 5 -> {
                                System.out.println("Exiting StackArrayed operations...");
                                break stack;
                            }
                            default -> System.out.println("Invalid choice. Please try again.");
                        }
                    }

                }
                case 3 -> {
                    System.out.println("Enter the maximum size of the circular queue: ");
                    int max = sc.nextInt();
                    ArrayedCircularQueue circularQueue = new ArrayedCircularQueue(max);
                    queue:
                    while (true) {
                        System.out.println("Circular Queue Operations:");
                        System.out.println(
                                """
                                        1. Enqueue element
                                        2. Dequeue element
                                        3. Display
                                        4. Exit
                                                """);
                        System.out.print("Enter your choice: ");
                        int queueChoice = sc.nextInt();
                        switch (queueChoice) {
                            case 1 -> {
                                System.out.print("Enter element to enqueue: ");
                                int element = sc.nextInt();
                                try {
                                    circularQueue.enQueue(element);
                                } catch (ArrayedOverflowException e) {
                                    System.out.println(e.getMessage());
                                }
                            }
                            case 2 -> {
                                try {
                                    int dequeuedElement = circularQueue.deQueue();
                                    System.out.println("Dequeued element: " + dequeuedElement);
                                } catch (EmptyArrayException e) {
                                    System.out.println(e.getMessage());
                                }
                            }
                            case 3 -> circularQueue.display();
                            case 4 -> {
                                System.out.println("Exiting Circular Queue operations...");
                                break queue;
                            }
                            default -> System.out.println("Invalid choice. Please try again.");
                        }
                    }
                   
                }
                case 4 -> {
                    System.out.println("Enter the maximum size of the deque: ");
                    int max = sc.nextInt();
                    ArrayedDeque deque = new ArrayedDeque(max);
                    deque:
                    while (true) {
                        System.out.println("Deque Operations:");
                        System.out.println(
                                """
                                        1. Insert at front
                                        2. Enqueue at back
                                        3. Dequeue from front
                                        4. Delete from back
                                        5. Display
                                        6. Exit
                                                """);
                        System.out.print("Enter your choice: ");
                        int dequeChoice = sc.nextInt();
                        switch (dequeChoice) {
                            case 1 -> {
                                System.out.print("Enter element to insert at front: ");
                                int element = sc.nextInt();
                                try {
                                    deque.insertAtFront(element);
                                } catch (ArrayedOverflowException e) {
                                    System.out.println(e.getMessage());
                                }
                            }
                            case 2 -> {
                                System.out.print("Enter element to enqueue at back: ");
                                int element = sc.nextInt();
                                try {
                                    deque.enQueue(element);
                                } catch (ArrayedOverflowException e) {
                                    System.out.println(e.getMessage());
                                }
                            }
                            case 3 -> {
                                try {
                                    int dequeuedElement = deque.deQueue();
                                    System.out.println("Dequeued from front: " + dequeuedElement);
                                } catch (EmptyArrayException e) {
                                    System.out.println(e.getMessage());
                                }
                            }
                            case 4 -> {
                                try {
                                    int deletedElement = deque.deleteFromBack();
                                    System.out.println("Deleted from back: " + deletedElement);
                                } catch (EmptyArrayException e) {
                                    System.out.println(e.getMessage());
                                }
                            }
                            case 5 -> deque.display();
                            case 6 -> {
                                System.out.println("Exiting Deque operations...");
                                break deque;
                            }
                            default -> System.out.println("Invalid choice. Please try again.");
                        }
                    }

                }
                case 5 -> {
                    System.out.println("Enter the maximum size of the circular deque: ");
                    int max = sc.nextInt();
                    ArrayedCircularDeque circularDeque = new ArrayedCircularDeque(max);
                    circularDeque:
                    while (true) {
                        System.out.println("Circular Deque Operations:");
                        System.out.println(
                                """
                                        1. Insert at front
                                        2. Enqueue at back
                                        3. Dequeue from front
                                        4. Delete from back
                                        5. Display
                                        6. Exit
                                                """);
                        System.out.print("Enter your choice: ");
                        int circularDequeChoice = sc.nextInt();
                        switch (circularDequeChoice) {
                            case 1 -> {
                                System.out.print("Enter element to insert at front: ");
                                int element = sc.nextInt();
                                try {
                                    circularDeque.insertAtFront(element);
                                } catch (ArrayedOverflowException e) {
                                    System.out.println(e.getMessage());
                                }
                            }
                            case 2 -> {
                                System.out.print("Enter element to enqueue at back: ");
                                int element = sc.nextInt();
                                try {
                                    circularDeque.enQueue(element);
                                } catch (ArrayedOverflowException e) {
                                    System.out.println(e.getMessage());
                                }
                            }
                            case 3 -> {
                                try {
                                    int dequeuedElement = circularDeque.deQueue();
                                    System.out.println("Dequeued from front: " + dequeuedElement);
                                } catch (EmptyArrayException e) {
                                    System.out.println(e.getMessage());
                                }
                            }
                            case 4 -> {
                                try {
                                    int deletedElement = circularDeque.deleteFromBack();
                                    System.out.println("Deleted from back: " + deletedElement);
                                } catch (EmptyArrayException e) {
                                    System.out.println(e.getMessage());
                                }
                            }
                            case 5 -> circularDeque.display();
                            case 6 -> {
                                System.out.println("Exiting Circular Deque operations...");
                                break circularDeque;
                            }
                            default -> System.out.println("Invalid choice. Please try again.");
                        }
                    }

                }
                case 6 -> {
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
