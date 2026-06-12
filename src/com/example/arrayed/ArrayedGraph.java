package com.example.arrayed;

import java.util.*;

public class ArrayedGraph {
    private int[][] adjacencyMatrix;
    private int numVertices;

    public ArrayedGraph(int numVertices) {
        this.numVertices = numVertices;
        this.adjacencyMatrix = new int[numVertices][numVertices];
    }

    public void addEdge(int source, int destination) {
        if (source < 0 || source >= numVertices || destination < 0 || destination >= numVertices) {
            throw new IllegalArgumentException("Source and destination must be between 0 and " + (numVertices - 1));
        }
        adjacencyMatrix[source][destination] = 1; // Assuming a directed graph
    }

    public void removeEdge(int source, int destination) {
        if (source < 0 || source >= numVertices || destination < 0 || destination >= numVertices) {
            throw new IllegalArgumentException("Source and destination must be between 0 and " + (numVertices - 1));
        }
        adjacencyMatrix[source][destination] = 0; // Assuming a directed graph
    }

    public boolean hasEdge(int source, int destination) {
        if (source < 0 || source >= numVertices || destination < 0 || destination >= numVertices) {
            throw new IllegalArgumentException("Source and destination must be between 0 and " + (numVertices - 1));
        }
        return adjacencyMatrix[source][destination] == 1;
    }

    public int getNumVertices() {
        return numVertices;
    } 

    public void traverseGraph(int startVertex) {
        if (startVertex < 0 || startVertex >= numVertices) {
            throw new IllegalArgumentException("Start vertex must be between 0 and " + (numVertices - 1));
        }
        boolean[] visited = new boolean[numVertices];
        // Queue<Integer> queue = new LinkedList<>();
        ArrayedCircularQueue queue = new ArrayedCircularQueue(numVertices);
        try {
            queue.add(startVertex);
        } catch (ArrayedOverflowException e) {
            System.out.println(e.getMessage());
            return;
        }
        visited[startVertex] = true;

        while (!queue.isEmpty()) {
            int currentVertex = queue.deQueue();
            System.out.print(currentVertex + " ");

            for (int i = 0; i < numVertices; i++) {
                if (adjacencyMatrix[currentVertex][i] == 1 && !visited[i]) {
                    try {
                        queue.add(i);
                    } catch (ArrayedOverflowException e) {
                        System.out.println(e.getMessage());
                        return;
                    }
                    //queue.add(i);
                    visited[i] = true;
                }
            }
        }
    }
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of vertices: ");
        int numVertices = sc.nextInt();
        ArrayedGraph graph = new ArrayedGraph(numVertices);

        graph.traverseGraph(0);

        sc.close();
    }
}

