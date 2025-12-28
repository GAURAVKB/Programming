package dsa.heap_priorityqueue;

import java.util.ArrayList;
import java.util.List;

public class HeapPractice {
    List<Integer> list = new ArrayList<>();

    public void insert(int data){
        list.add(data);
        int index = list.size() - 1;
        while(index > 0 && list.get((index - 1)/2) > list.get(index)){
            swap(index, (index-1)/2);
            index = (index-1)/2;
        }
    }

    public Integer delete(){
        if(list.isEmpty()){
            return null;
        }
        int min = list.get(0);
        list.set(0, list.get(list.size()-1));
        list.remove(list.size() -1);
        int index = 0;
        while(index < list.size()/2){
            int left = index*2+1;
            int right = index*2+2;
            int smaller = left;
            if(right < list.size() && list.get(right) < list.get(smaller)){
                smaller = right;
            }
            if(list.get(smaller) > list.get(index)){
                break;
            }
            swap(smaller, index);
            index = smaller;
        }
        return min;
    }

    public Integer getMin(){
        return list.isEmpty() ? null : list.get(0);
    }

    public List<Integer> heapSort(){
        List<Integer> res = new ArrayList<>();
        while(!list.isEmpty()){
            res.add(delete());
        }
        return res;
    }

    public void swap(int i, int j){
        int temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }
}
