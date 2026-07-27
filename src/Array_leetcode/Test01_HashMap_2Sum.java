package Array_leetcode;

import java.util.HashMap;
import java.util.Map;

public class Test01_HashMap_2Sum {

    public static int[] twoSum(int[] nums, int target) {

        int[] ans ={-1,-1};

        Map<Integer,Integer> map= new HashMap<>();
        for(int i=0;i<nums.length;i++){

            int rem = target - nums[i];

            if(map.containsKey(rem)){

                ans[0]=map.get(rem);
                ans[1]=i;
                return ans;
            }

            map.put(nums[i],i);

        }


        return ans;

    }

    static void main() {
        int arr[] = {2,11,7,15};
        int[] arr1=twoSum(arr,9);

        for(int elem:arr1){
            System.out.println(elem+" ");
        }
    }
}
