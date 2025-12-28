package dsa.arrays.backtracking;

import java.util.ArrayList;
import java.util.List;

public class Maze {
    public static void main(String[] args) {
//        List<String> ans = findPath("", 3,3);
//        ans.forEach(System.out::println);
        boolean[][] board = {
                {true, true, true},
                {true, true, true},
                {true, true, true}
        };
        findPathAllDirection("", board, 0,0);
    }

    static List<String> findPath(String p, int i, int j){
        if(i==1 && j==1){
            List<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        List<String> list = new ArrayList<>();
        if(i>1) {
            list.addAll(findPath(p + 'D', i - 1, j));
        }
        if(j>1){
        list.addAll(findPath(p+'R', i, j-1));
        }
        if(i>1 && j>1){
            list.addAll(findPath(p+'C', i-1, j-1));//'C' for diagonal traversal
        }

        return list;

    }

    static void findPathAllDirection(String p, boolean[][] board, int i, int j){
        if(i==board.length-1 && j==board[0].length-1){
            System.out.println(p);
            return;
        }

        if(!board[i][j]){
            return;
        }

        board[i][j] = false;


        if(i<board.length -1) {
            findPathAllDirection(p + 'D',board, i + 1, j);
        }
        if(j<board[0].length-1){
            findPathAllDirection(p+'R',board, i, j + 1);
        }
        if(i>0) {
            findPathAllDirection(p + 'U',board, i-1, j);
        }
        if(j>0){
            findPathAllDirection(p+'L',board, i, j-1);
        }

        board[i][j] = true;

    }
}
