package com.example.linky;

public class LinkyMinHeap<T extends Comparable<T>> extends LinkyBST<T> {
    public LinkyMinHeap() {
        super();
    }

    @Override
    public TreeNode<T> insertNode(TreeNode<T> node, T data) {
        if (node == null)
            return new TreeNode<>(data);

        if (data.compareTo(node.data) < 0) {
            node.left = insertNode(node.left, data);
        } else if (data.compareTo(node.data) > 0) {
            node.right = insertNode(node.right, data);
        } else {
            return node; // Duplicate keys not allowed
        }
        // Ensure the min-heap property is maintained
        if (node.left != null && node.left.data.compareTo(node.data) < 0) {
            T temp = node.data;
            node.data = node.left.data;
            node.left.data = temp;
        }
        if (node.right != null && node.right.data.compareTo(node.data) < 0) {
            T temp = node.data;
            node.data = node.right.data;
            node.right.data = temp;
        }

        return node;
    }

    private void heapify(TreeNode<T> node) {
        if (node == null) return;

        heapify(node.left);
        heapify(node.right);

        if (node.left != null && node.left.data.compareTo(node.data) < 0) {
            T temp = node.data;
            node.data = node.left.data;
            node.left.data = temp;
        }
        if (node.right != null && node.right.data.compareTo(node.data) < 0) {
            T temp = node.data;
            node.data = node.right.data;
            node.right.data = temp;
        }
    }

    public void minHeapify() {
        heapify(root);
    }

}
