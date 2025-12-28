package dsa.tree;

import java.util.Scanner;

public class BinaryTreeTest {
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();
        tree.populate(new Scanner(System.in));
        tree.display();
        //System.out.println(tree.height(tree.root,0));
    }
}
