package dsa.tree.segmentTree;

public class SengmentTree {
    STNode node;

    public static class STNode{
        int data;
        STNode left;
        STNode right;
        int startIndex;
        int endIndex;
        public STNode(int start, int end){
            this.startIndex = start;
            this.endIndex = end;
        }
    }

    public static void main(String[] args) {
        int [] arr = {3,8,6,7,-2,-8,4,9};
        SengmentTree sengmentTree = new SengmentTree(arr);
        sengmentTree.update(1, 5);
        System.out.println(sengmentTree.query(1,2));
    }

    public SengmentTree(int [] arr){
        this.node = constructSTree(arr, 0, arr.length-1);
    }

    private STNode constructSTree(int[] arr, int start, int end) {
        if(start == end){
            STNode leafNode = new STNode(start, end);
            leafNode.data = arr[start];
            return leafNode;
        }
        STNode node = new STNode(start, end);
        int mid = start + (end-start)/2;

        node.left = constructSTree(arr, start, mid);
        node.right = constructSTree(arr, mid+1, end);

        node.data = node.left.data + node.right.data;

        return node;

    }

    private void display(STNode node){

    }

    public int query(int start, int end){
        return query(node, start, end);
    }

    private int query(STNode node, int start, int end){
        if(node.startIndex>=start && node.endIndex <= end){
            return node.data;
        }else if(node.startIndex > end || node.endIndex < start){
            return 0;
        }else{
            return this.query(node.left, start, end) + this.query(node.right, start, end);
        }
    }

    public STNode update(int index, int data){
        this.node.data = update(this.node, index, data);
        return  node;
    }

    private  int update(STNode node, int index, int data){
        if(index >= node.startIndex && index <= node.endIndex){
            if(node.startIndex == index && node.endIndex == index){
                node.data = data;
                return node.data;
            }else{
                int leftValue = update(node.left, index, data);
                int rightValue = update(node.right, index, data);
                return leftValue +  rightValue;
            }
        }

        return node.data;
    }
}
