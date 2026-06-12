package com.example.linky;

public class Node<T> {
    T data;
    Node<T> next;
    Node<T> prev;

    
    public Node(T data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}

class TreeNode<T> extends Node<T> {
  
    TreeNode<T> left;
    TreeNode<T> right;
    int height;
    public TreeNode(T data) {
        super(data);
        this.left = null;
        this.right = null;
        this.height = 1;
    }
}

class GraphNode<T>{

    T data;
    T neighbor;
    public GraphNode(T data,T neighbor) {
        this.data = data;
        this.neighbor = neighbor;
    }
    GraphNode<T> neighbors[];

    public GraphNode(T data, GraphNode<T>[] neighbors) {
        this.data = data;
        this.neighbors = neighbors;
    }
}
