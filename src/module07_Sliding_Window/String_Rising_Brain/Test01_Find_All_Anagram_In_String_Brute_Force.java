package module07_Sliding_Window.String_Rising_Brain;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*Given two strings s and p, return an array of all the start indices of p's anagrams in s. You may return the answer in any order.



Example 1:

Input: s = "cbaebabacd", p = "abc"
Output: [0,6]
Explanation:
The substring with start index = 0 is "cba", which is an anagram of "abc".
The substring with start index = 6 is "bac", which is an anagram of "abc".*/

public class Test01_Find_All_Anagram_In_String_Brute_Force {


    public static List<Integer> findAnagrams(String s, String p) {

        List<Integer> res = new ArrayList<>();
      //mujhe i and j pointer lena chioye
     int n = s.length();
     int k = p.length();

     int[] pCount = new int[26];
     for(char c : p.toCharArray()){
         pCount[c-'a']++;
     }

     for(int i=0;i<= n-k;i++){
         int[] sCount = new int[26];


         for (int j=0;j<i+k-1;j++){
             sCount[s.charAt(j)-'a']++;
         }
         if(Arrays.equals(pCount,sCount)){
             res.add(i);
         }
     }
      return res;
    }
    static void main() {

        String s ="cbaebabacd";
        String p ="abc";

        List<Integer> ans=findAnagrams(s,p);
        System.out.println(ans);


    }
}
