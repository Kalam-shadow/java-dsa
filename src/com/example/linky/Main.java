package com.example.linky;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Linky Data Structures!");

        while (true) {
            System.out.println("Press Enter to continue...");
            sc.nextLine();

            int choice = 0;
            System.out.println("""
                Structures to work with:
                        1. Linked List
                        2. Doubly Linked List
                        3. Stack
                        4. Queue
                        5. Circular Queue
                        6. Circular Deque
                        7. Binary Search Tree
                        8. Exit
                    """);
            System.out.println("Please select a data structure to work with:");
            choice = sc.nextInt();
            switch (choice) {
                case 1 -> {
                    System.out.println("Linked List selected.");
                    // Implement Linked List operations here
                    SingleLinkyList<Integer> list = new SingleLinkyList<>();
                    list.add(10);
                    list.add(20);   
                    list.add(30);
                    list.insertAtFront(5);
                    list.printList();
                    list.reverseList();
                    list.printList();
                    sc.nextLine();
                }
                case 2 -> {
                    System.out.println("Doubly Linked List selected.");
                    // Implement Doubly Linked List operations here
                }
                case 3 -> {
                    System.out.println("Stack selected.");
                    // Implement Stack operations here
                }
                case 4 -> {
                    System.out.println("Queue selected.");
                    // Implement Queue operations here
                }
                case 5 -> {
                    System.out.println("Circular Queue selected.");
                    // Implement Circular Queue operations here
                }
                case 6 -> {
                    System.out.println("Circular Deque selected.");
                    // Implement Circular Deque operations here
                }
                case 7 -> {
                    System.out.println("Binary Search Tree selected.");
                    LinkyBST<Integer> tree = new LinkyBST<>();
                    tree.insert(10);
                    tree.insert(5);
                    tree.insert(15);
                    try {
                        tree.display(1);
                    } catch (LinkyUnderflowException e) {
                        System.out.println(e.getMessage());
                    }
                    sc.nextLine();
                    // Implement more Binary Search Tree operations here
                }
                case 8 -> {
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
