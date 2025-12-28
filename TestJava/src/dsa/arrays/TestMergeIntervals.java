package dsa.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TestMergeIntervals {
    public static void main(String[] args) {
        int [][] arr = new int[][]{{1,3},{2,6},{8,10},{15,18}};
        System.out.println(Arrays.deepToString(merge(arr)));
    }
    public static int[][] merge(int[][] intervals) {
        List<int[]> res = new ArrayList<>();
        //int[] flat = Arrays.stream(intervals).flatMapToInt(Arrays::stream).toArray();
        int[] current = intervals[0];
        for(int i =1; i< intervals.length; i++){
            int firstLast = current[1];
            int secondFirst = intervals[i][0];
            int secondLast = intervals[i][1];
            if(firstLast >= secondFirst){
                current[1] = Math.max(firstLast, secondLast);
            }else{
                res.add(current);
                current = intervals[i];
            }
        }
        res.add(current);
        return res.toArray(new int[res.size()][]);
    }
}
