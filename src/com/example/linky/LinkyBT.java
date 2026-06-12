package com.example.linky;

public class LinkyBT<T extends Comparable<T>> {
    TreeNode<T> root;
    public LinkyBT(){
        this.root = null;
    }

    public void insert(T data){
        TreeNode<T> newNode = new TreeNode<>(data);
        if(root == null){
            root = newNode;
            return;
        }
        LinkyQueue<TreeNode<T>> queue = new LinkyQueue<>();
        queue.enqueue(root);
        while(!queue.isEmpty()){
            TreeNode<T> current = null;
            try{
                current = queue.dequeue();
            } catch (LinkyUnderflowException e) {
                System.out.println(e.getMessage());
                return;
            }
            if(current.left == null){
                current.left = newNode;
                return;
            } else {
                queue.enqueue(current.left);
            }
            if(current.right == null){
                current.right = newNode;
                return;
            } else {
                queue.enqueue(current.right);
            }
        }
    }

    public void BFS(){
        if(root == null){
            System.out.println("Tree is empty.");
            return;
        }
        LinkyQueue<TreeNode<T>> queue = new LinkyQueue<>();
        queue.enqueue(root);
        while(!queue.isEmpty()){
            TreeNode<T> current = null;
            try{
                current = queue.dequeue();
            } catch (LinkyUnderflowException e) {
                System.out.println(e.getMessage());
                return;
            }
            System.out.print(current.data + " ");
            if(current.left != null){
                queue.enqueue(current.left);
            }
            if(current.right != null){
                queue.enqueue(current.right);
            }
        }
        System.out.println();
    }

    public void BFS(T excludeValue){
        if(root == null){
            System.out.println("Tree is empty.");
            return;
        }
        LinkyQueue<TreeNode<T>> queue = new LinkyQueue<>();
        queue.enqueue(root);
        while(!queue.isEmpty()){
            TreeNode<T> current = null;
            try{
                current = queue.dequeue();
            } catch (LinkyUnderflowException e) {
                System.out.println(e.getMessage());
                return;
            }
            if(current.left != null){
                queue.enqueue(current.left);
            }
            if(current.right != null){
                queue.enqueue(current.right);
            }
            if(current.data.compareTo(excludeValue) == 0){
                continue;
            }
            System.out.print(current.data + " ");
        }
        System.out.println();
    }

    public void displaySpiral(){
        LinkyStack<TreeNode<T>> stack = new LinkyStack<>();
        LinkyQueue<TreeNode<T>> queue = new LinkyQueue<>();

        queue.enqueue(root);
        boolean leftToRight = true;

        while(!queue.isEmpty()){
            int levelSize = (int) queue.getSize();
            for(int i = 0; i < levelSize; i++){
                TreeNode<T> current = null;
                try{
                    current = queue.dequeue();
                } catch (LinkyUnderflowException e) {
                    System.out.println(e.getMessage());
                    return;
                }
                if(leftToRight){
                    System.out.print(current.data + " ");
                } else {
                    stack.push(current);
                }
                if(current.left != null){
                    queue.enqueue(current.left);
                }
                if(current.right != null){
                    queue.enqueue(current.right);
                }
            }
            while(!stack.isEmpty()){
                try{
                    TreeNode<T> node = stack.pop();
                    System.out.print(node.data + " ");
                } catch (LinkyUnderflowException e) {
                    System.out.println(e.getMessage());
                    return;
                }
            }
            leftToRight = !leftToRight;
        }
        System.out.println();
    }

    public void displaySpiral(T excludeValue){
        LinkyStack<TreeNode<T>> stack = new LinkyStack<>();
        LinkyQueue<TreeNode<T>> queue = new LinkyQueue<>();

        queue.enqueue(root);
        boolean leftToRight = false;

        while(!queue.isEmpty()){
            int levelSize = (int) queue.getSize();
            for(int i = 0; i < levelSize; i++){
                TreeNode<T> current = null;
                try{
                    current = queue.dequeue();
                } catch (LinkyUnderflowException e) {
                    System.out.println(e.getMessage());
                    return;
                }
                if(leftToRight){
                    if(current.data.compareTo(excludeValue) != 0){
                        System.out.print(current.data + " ");
                    }
                } else {
                    stack.push(current);
                }
                if(current.left != null){
                    queue.enqueue(current.left);
                }
                if(current.right != null){
                    queue.enqueue(current.right);
                }
            }
            while(!stack.isEmpty()){
                try{
                    TreeNode<T> node = stack.pop();
                    if(node.data.compareTo(excludeValue) != 0){
                        System.out.print(node.data + " ");
                    }
                } catch (LinkyUnderflowException e) {
                    System.out.println(e.getMessage());
                    return;
                }
            }
            leftToRight = !leftToRight;
        }
        System.out.println();
    }


    public void displaySpiral2(){
        if (root == null) {
            System.out.println("Tree is empty.");
            return;
        }
        LinkyDeque<TreeNode<T>> deque = new LinkyDeque<>();
        boolean leftToRight = true;

        deque.insertAtBack(root);

        while (!deque.isEmpty()) {
            int levelSize = (int) deque.getSize();
            if (leftToRight) {
                for (int i = 0; i < levelSize; i++) {
                    TreeNode<T> current = null;
                    try {
                        current = deque.removeFromFront();
                    } catch(LinkyUnderflowException e){
                        System.out.println(e.getMessage());
                        return;
                    }
                    System.out.print(current.data + " ");
                    if (current.left != null) {
                        deque.insertAtBack(current.left);
                    }
                    if (current.right != null) {
                        deque.insertAtBack(current.right);
                    }
                }
            } else {
                for (int i = 0; i < levelSize; i++) {
                    TreeNode<T> current = null;
                    try {
                        current = deque.removeFromBack();
                    } catch(LinkyUnderflowException e){
                        System.out.println(e.getMessage());
                        return;
                    }
                    System.out.print(current.data + " ");
                    if (current.right != null) {
                        deque.insertAtFront(current.right);
                    }
                    if (current.left != null) {
                        deque.insertAtFront(current.left);
                    }
                }
            }
            leftToRight = !leftToRight;
        }
        System.out.println();
    }
     public void displaySpiral2(T data){
        if (root == null) {
            System.out.println("Tree is empty.");
            return;
        }
        LinkyDeque<TreeNode<T>> deque = new LinkyDeque<>();
        boolean leftToRight = true;

        deque.insertAtBack(root);

        while (!deque.isEmpty()) {
            int levelSize = (int) deque.getSize();
            if (leftToRight) {
                for (int i = 0; i < levelSize; i++) {
                    TreeNode<T> current = null;
                    try {
                        current = deque.removeFromFront();
                    } catch(LinkyUnderflowException e){
                        System.out.println(e.getMessage());
                        return;
                    }
                    if (current.data.compareTo(data) != 0) {
                        System.out.print(current.data + " ");
                    }
                    if (current.left != null) {
                        deque.insertAtBack(current.left);
                    }
                    if (current.right != null) {
                        deque.insertAtBack(current.right);
                    }
                }
            } else {
                for (int i = 0; i < levelSize; i++) {
                    TreeNode<T> current = null;
                    try {
                        current = deque.removeFromBack();
                    } catch(LinkyUnderflowException e){
                        System.out.println(e.getMessage());
                        return;
                    }
                    if (current.data.compareTo(data) != 0) {
                        System.out.print(current.data + " ");
                    }
                    if (current.right != null) {
                        deque.insertAtFront(current.right);
                    }
                    if (current.left != null) {
                        deque.insertAtFront(current.left);
                    }
                }
            }
            leftToRight = !leftToRight;
        }
        System.out.println();
    }

}
