package dsa.tree;

import java.util.Scanner;

public class BinaryTree {
    public BinaryTreeNode root;

    public void populate(Scanner sc){
        System.out.printf("Enter the root node");
        root = new BinaryTreeNode(sc.nextInt());
        polulate(sc, root);
    }
    private void polulate(Scanner sc, BinaryTreeNode node){
        System.out.printf("Do you want left of ", +node.data);
        if(sc.nextBoolean()){
            System.out.printf("Enter left element");
            node.left = new BinaryTreeNode(sc.nextInt());
            polulate(sc, node.left);
        }
        System.out.printf("Do you want right of ", +node.data);
        if(sc.nextBoolean()){
            System.out.printf("Enter right element");
            node.right = new BinaryTreeNode(sc.nextInt());
            polulate(sc, node.right);
        }
    }

    public void display(){
        display(this.root);
    }

    private void display(BinaryTreeNode node){
        if(node == null){
            return;
        }
        System.out.println(node.data);
        display(node.left);
        display(node.right);
    }

    int diameter;
    public int height(BinaryTreeNode node){
        if(node == null){
            return 0;
        }
        int left = height(node.left);
        int right = height(node.right);
        int dia = left + right +1;
        diameter = Math.max(diameter, dia);
        return Math.max(left, right) + 1;
    }
}
