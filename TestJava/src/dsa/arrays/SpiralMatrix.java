package dsa.arrays;

import java.util.ArrayList;
import java.util.List;

public class SpiralMatrix {
    public static void main(String[] args) {
        int[][] input = new int[][]{{1,2,3},{4,5,6},{7,8,9}};
        System.out.println(spiralOrder(input));
    }
    public static List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> list = new ArrayList<>();
        int iStart = 0;
        int jStart = 0;
        int iEnd = matrix.length-1;
        int jEnd = matrix[0].length-1;

        while(iStart<=iEnd && jStart<=jEnd){
            for(int i = jStart;i<=jEnd;i++){
                list.add(matrix[iStart][i]);
            }
            iStart++;
            for(int i = iStart;i<=iEnd;i++){
                list.add(matrix[i][jEnd]);
            }
            jEnd--;
            if (iStart <= iEnd) {
                for (int i = jEnd; i >= jStart; i--) {
                    list.add(matrix[iEnd][i]);
                }
                iEnd--;
            }
            if (jStart <= jEnd) {
                for (int i = iEnd; i >= iStart; i--) {
                    list.add(matrix[i][jStart]);
                }
                jStart++;
            }
        }

        return list;
    }
}
