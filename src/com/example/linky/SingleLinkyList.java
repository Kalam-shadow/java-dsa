package com.example.linky;

import java.util.function.Function;

public class SingleLinkyList<T>  {
    Node<T> head;
    Node<T> tail;
    long size;

    public SingleLinkyList() {
        this.head = this.tail = null;
        this.size = 0;
    }

    public void add(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    public void insertAtBack(T data) {
        add(data);
    }

    public void insertAtFront(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head = newNode;
        }
        size++;
    }

    public void insertAtPosition(T data, long position) throws InvalidPositionException {
        if (position < 1 || position > size + 1) {
            throw new InvalidPositionException("Invalid position!! Position should be between 1 and " + (size + 1));
        }
        if (position == 1) {
            insertAtFront(data);
            return;
        }
        if (position == size + 1) {
            insertAtBack(data);
            return;
        }
        Node<T> newNode = new Node<>(data);
        Node<T> current = head;
        for (long i = 1; i < position - 1; i++) {
            current = current.next;
        }
        newNode.next = current.next;
        current.next = newNode;
        size++;
    }

    public void addStringToList(String str, char delimiter, Function<String, T> parser) {
        String[] parts = str.split(String.valueOf(delimiter));
        for (String part : parts) {
            // System.out.println("Part: " + part);
            T value = parser.apply(part.trim());
            add(value);
        }
    }

    public void addStringToList(String str, Function<String, T> parser) {
        StringBuilder result = new StringBuilder();
        StringBuilder current = new StringBuilder();

        for (char c : str.toCharArray()) {
            if (Character.isDigit(c)) {
                current.append(c);
            } else if (current.length() > 0) {
                if (result.length() > 0)
                    result.append(",");
                result.append(current);
                current.setLength(0);
            }
        }

        // Flush last number if string ends with digits
        if (current.length() > 0) {
            if (result.length() > 0)
                result.append(",");
            result.append(current);
        }
        if (result.length() > 0) {
            // System.out.println(result);
            addStringToList(result.toString(), ',', parser); // assuming overload exists
        }
    }

    public void lastBeforeVal() {
        if (head == null) {
            System.out.println("list is empty.");
            return;
        } else if (head.next == null) {
            System.out.println("only one element in the list.");
            return;
        }
        Node<T> current = head;
        Node<T> previous = null;
        while (current.next != null) {
            previous = current;
            current = current.next;
        }
        System.out.println(previous.data);
    }

    public void arrayToList(T[] arr) {
        for (T num : arr) {
            add(num);
        }
    }


    public void rotateRight() {
        if (head == null || head.next == null) {
            return; // No rotation needed for empty or single-node list
        }
        Node<T> current = head;
        while (current.next != null) {
            current = current.next; // Move to the last node
        }
        current.next = head; // Link last node to the head
        head = head.next; // Update head to the second node
        current.next.next = null; // Set new tail's next to null
    }

    public void rotateLeft() {
        if (head == null || head.next == null) {
            return; // No rotation needed for empty or single-node list
        }
        Node<T> newHead = head.next; // The second node will become the new head
        Node<T> current = head;
        while (current.next != null) {
            current = current.next; // Move to the last node
        }
        current.next = head; // Link last node to the old head
        head.next = null; // Set old head's next to null
        head = newHead; // Update head to the new head
    }

    public void reverseList() {
        tail = head; // After reversal, the old head will become the new tail
        head = reverseListRec(head);
    }

    private Node<T> reverseListRec(Node<T> current) {
        if (current == null || current.next == null) {
            return current; // Base case: empty list or single node
        }
        Node<T> newHead = reverseListRec(current.next); // Recur for the rest of the list
        current.next.next = current; // Reverse the link
        current.next = null; // Set current node's next to null
        return newHead; // Return the new head of the reversed list
    }

    public boolean search(Node<T> head, T value) {
        
        if(head == null) {
            return false;
        }
        if(head.data.equals(value)) {
            return true;
        }
        return search(head.next, value); // Recursively search in the rest of the list
        // return false; // Value not found
    }

    public void printList() {
        Node<T> current = head;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }
}
