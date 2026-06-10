package module07_Sliding_Window;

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
