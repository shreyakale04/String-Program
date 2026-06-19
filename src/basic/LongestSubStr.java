package basic;

import java.util.HashSet;
import java.util.Set;

public class LongestSubStr {

	public static int lengthOfLongestSubstring(String s) {

        Set<Character> set = new HashSet<>();

        int left = 0;
        int maxLength = 0;


        for(int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);


            // Remove duplicate characters
            while(set.contains(ch)) {

                set.remove(s.charAt(left));
                left++;
            }


            // Add current character
            set.add(ch);


            // Calculate window size
            maxLength = Math.max(maxLength, right - left + 1);
        }


        return maxLength;
    }


    public static void main(String[] args) {

        String s = "abcabcbb";

        int result = lengthOfLongestSubstring(s);
		
        System.out.println(result);
    }

}
