package com.example.linky;

public class LinkyBST<T extends Comparable<T>> {

    TreeNode<T> root;

    public LinkyBST() {
        this.root = null;
    }

    public void insert(T data) {
        TreeNode<T> newNode = new TreeNode<>(data);
        if (root == null) {
            root = newNode;
            return;
        }
        insertRec(root, newNode);
    }

    private void insertRec(TreeNode<T> current, TreeNode<T> newNode) {
        if (newNode.data.compareTo(current.data) < 0) {
            if (current.left == null) {
                current.left = newNode;
            } else {
                insertRec(current.left, newNode);
            }
        } else {
            if (current.right == null) {
                current.right = newNode;
            } else {
                insertRec(current.right, newNode);
            }
        }
    }

    public TreeNode<T> insertNode(TreeNode<T> root, T data) {
        if (root == null)
            return new TreeNode<>(data);
        if (root.data.compareTo(data) < 0) {
            root.right = insertNode(root.right, data);
        } else if (root.data.compareTo(data) > 0) {
            root.left = insertNode(root.left, data);
        }
        return root;
    }

    public void inOrderTraversal(TreeNode<T> root) {
        if (root == null)
            return;

        inOrderTraversal(root.left);
        System.out.print(root.data + " ");
        inOrderTraversal(root.right);
    }

    public void preOrderTraversal(TreeNode<T> root) {
        if (root == null)
            return;

        System.out.print(root.data + " ");
        preOrderTraversal(root.left);
        preOrderTraversal(root.right);
    }

    public void postOrderTraversal(TreeNode<T> root) {
        if (root == null)
            return;

        postOrderTraversal(root.left);
        postOrderTraversal(root.right);
        System.out.print(root.data + " ");
    }

    public T search(TreeNode<T> root, T value) {
        if (root == null || root.data.equals(value)) {
            return root == null ? null : root.data;
        }
        if (root.data.compareTo(value) > 0) {
            return search(root.left, value);
        }
        return search(root.right, value);
    }
    
    
    public void display(int order) throws LinkyUnderflowException {
        if (root == null) {
            throw new LinkyUnderflowException("Tree is empty.");
        }
        switch (order) {
            case 1 -> {
                System.out.println("In-order Traversal:");
                inOrderTraversal(root);
            }
            case 2 -> {
                System.out.println("Pre-order Traversal:");
                preOrderTraversal(root);
            }
            case 3 -> {
                System.out.println("Post-order Traversal:");
                postOrderTraversal(root);
            }
            default -> System.out.println("Invalid traversal order.");
        }
        System.out.println();
    }
}
