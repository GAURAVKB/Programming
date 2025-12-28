package dsa.tree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BFS {
    public static void main(String[] args) {

    }

    public List<List<Integer>> levelOrder(BinaryTreeNode root){
        List<List<Integer>> res = new ArrayList<>();
        if(root == null){
            return res;
        }
        Queue<BinaryTreeNode> queue = new LinkedList<>();

        queue.add(root);

        while(!queue.isEmpty()){
            List<Integer> list = new ArrayList<>();
            int levelSize = queue.size();
            for(int i=0;i<levelSize;i++){
                BinaryTreeNode node = queue.remove();
                list.add(node.data);
                if(node.left!=null){
                    queue.add(node.left);
                }
                if(node.right!=null){
                    queue.add(node.right);
                }
            }
            res.add(list);
        }

        return res;

    }
}
