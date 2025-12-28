package dsa.arrays;

import java.util.Arrays;

public class RotateArray2d {
    public static void main(String[] args) {
        int[][] matrix = new int[][]{{1,2,3},{4,5,6},{7,8,9}};
        rotateInPlace(matrix);
    }
    public static void rotateInPlace(int[][] matrix) {
        for(int i = 0;i< matrix.length;i++){
            for(int j = i; j<matrix.length;j++){
                if( i == j){
                    continue;
                }else{
                    int temp = matrix[i][j];
                    matrix[i][j] = matrix[j][i];
                    matrix[j][i] = temp;
                }
            }
        }
        System.out.println(Arrays.deepToString(matrix));
        int matrixLength = matrix.length -1;
        for(int i = 0; i< matrix.length; i++){
            for(int j = 0;j< matrix.length/2;j++){
                int temp = matrix[i][matrixLength - j];
                matrix[i][matrixLength - j] = matrix[i][j];
                matrix[i][j] = temp;
            }
        }
        System.out.println(Arrays.deepToString(matrix));
    }
    public static void rotate(int[][] matrix) {
        int[][] res = new int[matrix.length][matrix.length];
        int i =0, j = 0;
        int right = matrix.length-1;
        int top = 0;
        int bottom = right;
        int left = 0;
        while(left<=right){
            res[i][j] = matrix[bottom][left];
            j++;
            if(j > right){
                i++;
                j = 0;
            }

            bottom--;
            if(top>bottom){
                left++;
                bottom = right;
            }
        }
        System.out.println(Arrays.deepToString(res));
    }
}
