package com.example.linky;

public class LinkyAVL<T extends Comparable<T>> extends LinkyBST<T> {
    public LinkyAVL() {
        super();
    }
    private int getHeight(TreeNode<T> node) {
        return node == null ? 0 : node.height;
    }

    private int getBalance(TreeNode<T> node) {
        return node == null ? 0 : getHeight(node.left) - getHeight(node.right);
    }

    private TreeNode<T> rightRotate(TreeNode<T> y) {
        TreeNode<T> x = y.left;
        TreeNode<T> T2 = x.right;

        x.right = y;
        y.left = T2;

        y.height = 1 + Math.max(getHeight(y.left), getHeight(y.right));
        x.height = 1 + Math.max(getHeight(x.left), getHeight(x.right));

        return x;
    }

    private TreeNode<T> leftRotate(TreeNode<T> x) {
        TreeNode<T> y = x.right;
        TreeNode<T> T2 = y.left;

        y.left = x;
        x.right = T2;

        x.height = 1 + Math.max(getHeight(x.left), getHeight(x.right));
        y.height = 1 + Math.max(getHeight(y.left), getHeight(y.right));

        return y;
    }

    public void leftRightRotate(TreeNode<T> node) {
        node.left = leftRotate(node.left);
        rightRotate(node);
    }
    

    public void rightLeftRotate(TreeNode<T> node) {
        node.right = rightRotate(node.right);
        leftRotate(node);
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

        node.height = 1 + Math.max(getHeight(node.left), getHeight(node.right));
        int balance = getBalance(node);

        // Left Left Case
        if (balance > 1 && data.compareTo(node.left.data) < 0)
            return rightRotate(node);

        // Right Right Case
        if (balance < -1 && data.compareTo(node.right.data) > 0)
            return leftRotate(node);

        // Left Right Case
        if (balance > 1 && data.compareTo(node.left.data) > 0) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // Right Left Case
        if (balance < -1 && data.compareTo(node.right.data) < 0) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }
    

    public void delete(T data) {
        root = deleteNode(root, data);
    }
    public TreeNode<T> deleteNode(TreeNode<T> root, T key) {
        if (root == null)
            return root;

        if (key.compareTo(root.data) < 0)
            root.left = deleteNode(root.left, key);
        else if (key.compareTo(root.data) > 0)
            root.right = deleteNode(root.right, key);
        else {
            if ((root.left == null) || (root.right == null)) {
                TreeNode<T> temp = null;
                if (temp == root.left)
                    temp = root.right;
                else
                    temp = root.left;

                if (temp == null) {
                    root = null;
                } else {
                    root = temp;
                }
            } else {
                TreeNode<T> temp = minValueNode(root.right);
                root.data = temp.data;
                root.right = deleteNode(root.right, temp.data);
            }
        }

        if (root == null)
            return root;

        root.height = 1 + Math.max(getHeight(root.left), getHeight(root.right));
        int balance = getBalance(root);

        // Left Left Case
        if (balance > 1 && getBalance(root.left) >= 0)
            return rightRotate(root);

        // Left Right Case
        if (balance > 1 && getBalance(root.left) < 0) {
            root.left = leftRotate(root.left);
            return rightRotate(root);
        }

        // Right Right Case
        if (balance < -1 && getBalance(root.right) <= 0)
            return leftRotate(root);

        // Right Left Case
        if (balance < -1 && getBalance(root.right) > 0) {
            root.right = rightRotate(root.right);
            return leftRotate(root);
        }

        return root;
    }

    private TreeNode<T> minValueNode(TreeNode<T> node) {
        TreeNode<T> current = node;
        while (current.left != null)
            current = current.left;
        return current;
    }

}
