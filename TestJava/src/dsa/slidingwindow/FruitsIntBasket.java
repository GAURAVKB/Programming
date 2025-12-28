package dsa.slidingwindow;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class FruitsIntBasket {
    public static void main(String[] args) {
        System.out.println(findMaxFruits(new int[]{3,3,3,1,2,1,1,2,3,3,4}));
    }

    //numbers denotes the type of fruits, we need to find the max consecutive number of two types of fruits
    private static int findMaxFruits(int[] fruits) {
        if(fruits.length<3){
            return fruits.length;
        }
        int maxFruits = 0;
        Map<Integer, Integer> map = new HashMap<>();
        int r = 0, l = 0;
        //3,3,3,1,2,1,1,2,3,3,4
        while(r<fruits.length){
            if(map.containsKey(fruits[r])){
                    map.put(fruits[r],map.get(fruits[r])+1);
                    r++;
            }else{
                if(map.size() < 2){
                    map.put(fruits[r++], 1);
                }else{
                    int leftFruit = fruits[l++];
                    map.put(leftFruit, map.get(leftFruit) - 1);
                    if (map.get(leftFruit) == 0) {
                        map.remove(leftFruit);
                    }
                }
            }
            maxFruits = Math.max(maxFruits, r-l);
        }

        return maxFruits;
    }


}
