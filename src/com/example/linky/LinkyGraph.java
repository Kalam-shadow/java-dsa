package com.example.linky;

import java.util.*;

public class LinkyGraph<T> {
    
    List<GraphNode<T>> edgeList = new ArrayList<>();

    public void addNode(T data, T neighbor) {
        edgeList.add(new GraphNode<>(data, neighbor));
    }

    // Overloaded method to add a node with multiple neighbors
    public void addNode(T data, GraphNode<T>[] neighbors) {
        edgeList.add(new GraphNode<>(data, neighbors));
    }

    public void displayGraph() {
        for (GraphNode<T> node : edgeList) {
            System.out.print("Node: " + node.data + " -> Neighbors: ");
            if (node.neighbors != null) {
                for (GraphNode<T> neighbor : node.neighbors) {
                    System.out.print(neighbor.data + " ");
                }
            } else {
                System.out.print(node.neighbor);
            }
            System.out.println();
        }
    }

    public void bfs(T start) {
        Set<T> visited = new HashSet<>();
        Queue<T> queue = new LinkedList<>();

        visited.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {
            T current = queue.poll();
            System.out.print(current + " ");

            for (GraphNode<T> node : edgeList) {
                if (node.data.equals(current)) {
                    if (node.neighbors != null) {
                        for (GraphNode<T> neighbor : node.neighbors) {
                            if (!visited.contains(neighbor.data)) {
                                visited.add(neighbor.data);
                                queue.add(neighbor.data);
                            }
                        }
                    } else if (!visited.contains(node.neighbor)) {
                        visited.add(node.neighbor);
                        queue.add(node.neighbor);
                    }
                }
            }
        }
    }


}