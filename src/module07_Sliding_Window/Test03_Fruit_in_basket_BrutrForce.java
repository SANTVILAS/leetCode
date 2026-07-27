package module07_Sliding_Window;

import com.sun.security.jgss.GSSUtil;

import java.util.HashMap;

public class Test03_Fruit_in_basket_BrutrForce {


    public static int totalFruit(int[] fruits) {
         int ans =0;

         for(int left=0;left<fruits.length;left++){

             HashMap<Integer,Integer> map = new HashMap<>();
             int count = 0;

             for(int right =left;right<fruits.length;right++){

                 map.put(fruits[right],map.getOrDefault(fruits[right],0)+1);

                 if(map.size()>2){
                     break;
                 }

                 count++;
             }

               ans= Math.max(count,ans);


         }

         return ans;
    }
    static void main() {

        int arr[] = {1,2,3,2,2};
        int maxFruitInBuket=totalFruit(arr);
        System.out.println(maxFruitInBuket);
    }
}
