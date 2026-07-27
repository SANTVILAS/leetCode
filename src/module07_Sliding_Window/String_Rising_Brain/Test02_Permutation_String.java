package module07_Sliding_Window.String_Rising_Brain;


//
//https://leetcode.com/problems/permutation-in-string/description/


/*
Given two strings s1 and s2, return true if s2 contains a permutation of s1, or false otherwise.

In other words, return true if one of s1's permutations is the substring of s2.



Example 1:

Input: s1 = "ab", s2 = "eidbaooo"
Output: true
Explanation: s2 contains one permutation of s1 ("ba").
Example 2:

Input: s1 = "ab", s2 = "eidboaoo"
Output: false*/

import java.util.HashMap;

public class Test02_Permutation_String {




        public static boolean checkInclusion(String s1, String s2) {

            // Frequency map of s1
            HashMap<Character, Integer> s1Map = new HashMap<>();

            for (int i = 0; i < s1.length(); i++) {
                s1Map.put(
                        s1.charAt(i),
                        s1Map.getOrDefault(s1.charAt(i), 0) + 1
                );
            }

            // Check every window of size s1.length() in s2
            for (int i = 0; i <= s2.length() - s1.length(); i++) {

                HashMap<Character, Integer> s2Map = new HashMap<>();

                // Build frequency map for current window
                for (int j = i; j < i + s1.length(); j++) {

                    s2Map.put(
                            s2.charAt(j),
                            s2Map.getOrDefault(s2.charAt(j), 0) + 1
                    );
                }

                // Compare maps
                if (s1Map.equals(s2Map)) {
                    return true;
                }
            }

            return false;
        }

    static void main() {
        String s2 = "eidbaooo";
        String s1 = "ab";

        boolean ans=checkInclusion(s1,s2);
        System.out.println(ans);
    }

 }
