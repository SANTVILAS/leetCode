package module07_Sliding_Window;


/*
Algorithm:
1. Initialize two variables:
   - current_Count = 0 (to count consecutive 1's)
   - max_Count = 0 (to store the maximum consecutive 1's found so far)

2. Traverse the array from left to right.

3. For each element:
   a. If the element is 1:
      - Increment current_Count.
   b. If the element is 0:
      - Update max_Count with the maximum of max_Count and current_Count.
      - Reset current_Count to 0.

4. After the loop, update max_Count one more time because
   the array may end with consecutive 1's.

5. Return max_Count.

*/
 //*/


public class Test02_Max_Consecutive_Sliding_Window {

    public static int maxConsecutiveOnes(int arr[]){

        int max_Count =0 ;
        int current_Count =0 ;

        for(int i=0;i<arr.length;i++){
            if(arr[i]==1){
                current_Count++;
            }else{
                max_Count=Math.max(max_Count,current_Count);
                current_Count=0;
            }
        }
        max_Count=Math.max(max_Count,current_Count);
        return max_Count;
    }

        static void main() {
            int arr[] ={1,1,0,1,1,1};
            int countAns=maxConsecutiveOnes(arr);
            System.out.println(countAns);

        }

}
