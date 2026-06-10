package module07_Sliding_Window;


//https://leetcode.com/problems/number-of-sub-arrays-of-size-k-and-average-greater-than-or-equal-to-threshold/
public class Test01_Leetcode_1343 {

    private static int countSubArrayGreaterThanThresold(int[] arr, int k,int t) {

        int sum = 0;int count =0;

        // First window
        for (int i = 0; i < k; i++) {
            sum += arr[i];
        }

        if(sum/k>=t){
             count++;
        }

        int maxSum = sum;

        int i = 0;
        int j = k;

        while (j < arr.length) {

            sum = sum - arr[i] + arr[j];

            if(sum/k>=t){
                count++;
            }

            i++;
            j++;
        }

        return count;
    }

    static void main() {
        int[] arr = {2,2,2,2,5,5,5,8};

        int maxSumAns = countSubArrayGreaterThanThresold(arr, 3,4);

        System.out.println(maxSumAns);
    }
}
