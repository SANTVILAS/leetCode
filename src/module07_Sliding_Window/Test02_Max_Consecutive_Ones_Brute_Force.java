package module07_Sliding_Window;
// https://leetcode.com/problems/max-consecutive-ones/description/


public class Test02_Max_Consecutive_Ones_Brute_Force{

    public static int maxConsecutiveOnes(int arr[]){

        int maxLen=0;
       for(int i=0;i<arr.length;i++){
           int  len = 0;
           for(int j=i;j<arr.length;j++){

                if(arr[j]==1){
                    len++;
                    maxLen=Math.max(len,maxLen);
                }else {
                    break;
                }

           }

       }
      return maxLen;
    }

    static void main() {
     int arr[] ={1,1,0,1,1,1};
     int countAns=maxConsecutiveOnes(arr);
     System.out.println(countAns);

    }
}
