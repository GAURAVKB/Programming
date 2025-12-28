package dsa.tree;

public class IsCousins {
    public boolean isCousins(BinaryTreeNode root, int x, int y) {
        BinaryTreeNode node1 = find(root, x);
        BinaryTreeNode node2 = find(root, y);

        return (level(root, node1, 0) == level(root, node2, 0) && !isSiblings(root, node1, node2));
    }

    private boolean isSiblings(BinaryTreeNode node, BinaryTreeNode node1, BinaryTreeNode node2) {
        if(node == null){
            return false;
        }
        if(node.left == node1 && node.right == node2){
            return true;
        }
        if(node.left == node2 && node.right == node1){
            return true;
        }
        boolean n = isSiblings(node.left, node1, node2);
        if(n == true){
            return true;
        }

        return isSiblings(node.right, node1, node2);

    }

    public static BinaryTreeNode find(BinaryTreeNode node, int val){
        if(node == null){
            return null;
        }
        if(node.data == val){
            return node;
        }
        find(node.left, val);
        find(node.right, val);
        return null;
    }

    private static int level(BinaryTreeNode node, BinaryTreeNode x, int l){
        if(node == null){
            return 0;
        }

        if(node == x){
            return l;
        }

        int lev = level(node.left, x, l+1);

        if(lev != 0){
            return lev;
        }

        return level(node.right, x, l+1);
    }

}
