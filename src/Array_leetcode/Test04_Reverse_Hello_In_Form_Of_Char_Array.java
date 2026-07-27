package Array_leetcode;


import java.util.Arrays;

//https://leetcode.com/problems/reverse-string/description/
public class Test04_Reverse_Hello_In_Form_Of_Char_Array {

    public static void reverseString(char[] s) {


        //that is 2 pointer technique

       int i=0;
       int j=s.length-1;

       while(i<j){
           char temp = s[i];
           s[i]=s[j];
           s[j]=temp;
           i++;
           j--;
       }

       for (int k = 0; k < s.length; k++) {
           System.out.print(s[k]+" ");
       }


        System.out.println("==========================================");

    }

    public static void reverseString_Method_By_For_Loop(char[] s) {

        for(int i=0;i<s.length/2;i++){
            char temp = s[i];
            s[i]=s[s.length-1-i];
            s[s.length-1-i]=temp;
        }

        System.out.println(Arrays.toString(s));
    }


    public static char[] reverseString_Method_ByTaking_Space(char[] s) {

        char[] arr= new char[s.length];

        int count =0 ;
        for(int i=s.length-1;i>=0;i--){

            arr[count]=s[i];
            count++;
        }

        return arr;


    }







    public static void main(String[] args) {
        char s[] ={'h','e','l','l','o'};
        reverseString(s);
        System.out.println("==========================================");
        char str[] ={'h','e','l','l','o'};
        reverseString_Method_By_For_Loop(str);


        char str1[] ={'h','e','l','l','o'};
        char[] ans=reverseString_Method_ByTaking_Space(str1);

        System.out.println(Arrays.toString(ans));
    }
}
