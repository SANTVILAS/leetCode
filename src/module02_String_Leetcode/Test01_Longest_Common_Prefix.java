package module02_String_Leetcode;

import java.util.Arrays;

//Input: strs = ["flower","flow","flight"]
//Output: "fl"
public class Test01_Longest_Common_Prefix {



//    public static String longestCommonPrefix(String[] arr) {
//
//      // I need to return String as output
//        StringBuilder result  = new StringBuilder();
//
//
//        Arrays.sort(arr);
//
//        char[] first=arr[0].toCharArray();
//        char[] last = arr[arr.length-1].toCharArray();
//
//
//        for(int i=0;i<arr.length;i++){
//
//            if(first[i]!=last[i]){
//                break;
//            }
//             result.append(first[i]);
//        }
//      return result.toString();
//    }


    public static String longestCommonPrefix(String[] arr) {
        if (arr == null || arr.length == 0) {
            return "";
        }

        Arrays.sort(arr);

        char[] first = arr[0].toCharArray();
        char[] last = arr[arr.length - 1].toCharArray();

        String result = "";

        for (int i = 0; i < first.length && i < last.length; i++) {
            if (first[i] != last[i]) {
                break;
            }
            result += first[i]; // Concatenate character
        }

        return result;
    }


    public static void main(String[] args) {
           String arr[] =  {"flower","flow","flight"};
        String ans=longestCommonPrefix(arr);
        System.out.println(ans);

    }
}
