package dsa.tree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BFSTest {
    public List<List<Integer>> printBFS(BinaryTreeNode root){
        List<List<Integer>> lists = new ArrayList<>();
        Queue<BinaryTreeNode> queue = new LinkedList<>();
        queue.add(root);
        while(!queue.isEmpty()){

            List<Integer> list = new ArrayList<>();
            for(int i =0;i< queue.size();i++){
                BinaryTreeNode node = queue.remove();
                list.add(node.data);
                if(node.left!=null){
                    queue.add(node.left);
                }
                if(node.right!=null){
                    queue.add(node.right);
                }
            }
            lists.add(list);

        }
        return lists;
    }
}
