package dsa.heap_priorityqueue;

import java.util.ArrayList;
import java.util.List;

public class Heap {
    List<Integer> dataList = new ArrayList<>();

    public Integer getMin(){
        return dataList.isEmpty() ? null : dataList.get(0);
    }
    public void insert(Integer val) {
        dataList.add(val);
        int index = dataList.size() - 1;
        while (index > 0 && dataList.get(index) < dataList.get((index - 1) / 2)) {
            swap(index, (index - 1) / 2);
            index = (index - 1) / 2;
        }
    }

    public Integer removeMin() {
        if (dataList.isEmpty()) return null;

        int min = dataList.get(0);
        dataList.set(0, dataList.get(dataList.size() - 1));
        dataList.remove(dataList.size() - 1);

        int index = 0;
        int size = dataList.size();
        while (index * 2 + 1 < size) {
            int left = index * 2 + 1;
            int right = index * 2 + 2;
            int smallerChild = left;

            if (right < size && dataList.get(right) < dataList.get(left)) {
                smallerChild = right;
            }

            if (dataList.get(index) > dataList.get(smallerChild)) {
                swap(index, smallerChild);
                index = smallerChild;
            } else {
                break;
            }
        }
        return min;
    }


    public void swap(int i, int j){
        int temp = dataList.get(i);
        dataList.set(i, dataList.get(j));
        dataList.set(j, temp);
    }

    public List<Integer> heapSort(){
        List<Integer> list = new ArrayList<>();
        while(!dataList.isEmpty()){
            list.add(removeMin());
        }
        return list;
    }
}
