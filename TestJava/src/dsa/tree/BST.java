package dsa.tree;

public class BST {
    private BSTNode root;

    public int height(BSTNode node){
        if(node == null){
            return -1;
        }
        return node.height;
    }

    public void insert(int data){
        root = insert(data, root);
    }

    private BSTNode insert(int data, BSTNode node){
        if(node == null){
            BSTNode newNode = new BSTNode(data);
            return newNode;
        }
        if(data < node.data){
            node.left = insert(data, node.left);
        }else if(data > node.data){
            node.right = insert(data, node.right);
        }
        node.height = Math.max(height(node.left), height(node.right)) + 1;
        return node;
    }

    public void display(){
        display(this.root, "");
    }

    private void display(BSTNode node, String details){
        if(node == null){
            return;
        }
        System.out.println(details + node.data);
        display(node.left, "Left child of " + node.data + " : ");
        display(node.right, "Right child of " + node.data + " : ");

    }

    public boolean isBalanced(){
        return isBalanced(root);
    }
    private boolean isBalanced(BSTNode node){
        if(node == null){
            return true;
        }
        return Math.abs(height(node.left) - height(node.right)) <= 1 && isBalanced(node.left) && isBalanced(node.right);
    }
}
