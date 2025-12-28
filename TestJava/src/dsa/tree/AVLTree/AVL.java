package dsa.tree.AVLTree;

public class AVL {
    public class Node{
        private int val;
        private Node left;
        private Node right;
        private int height;
        public Node(int value){
            this.val = value;
        }
        public int getValue(){
            return val;
        }
    }

    private Node root;

    public int height(Node node){
        if(node == null){
            return -1;
        }
        return node.height;
    }

    public void insert(int data){
        root = insert(data, root);
    }

    private Node insert(int data, Node node){
        if(node == null){
            Node newNode = new Node(data);
            return newNode;
        }
        if(data < node.val){
            node.left = insert(data, node.left);
        }else if(data > node.val){
            node.right = insert(data, node.right);
        }
        node.height = Math.max(height(node.left), height(node.right)) + 1;
        return rotate(node);
    }

    public Node rotate(Node node){
        //if()
        return node;
    }

    public void display(){
        display(this.root, "");
    }

    private void display(Node node, String details){
        if(node == null){
            return;
        }
        System.out.println(details + node.val);
        display(node.left, "Left child of " + node.val + " : ");
        display(node.right, "Right child of " + node.val + " : ");

    }

    public boolean isBalanced(){
        return isBalanced(root);
    }
    private boolean isBalanced(Node node){
        if(node == null){
            return true;
        }
        return Math.abs(height(node.left) - height(node.right)) <= 1 && isBalanced(node.left) && isBalanced(node.right);
    }
}

