package com.advance;

import java.util.HashMap;

import java.util.Map;


public class MinimumSub {

	public static String minWindow(String s, String t) {

        if (s.length() < t.length())
            return "";

        Map<Character, Integer> map = new HashMap<>();

        // Store frequency of pattern characters
        for (char c : t.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        int left = 0;
        int right = 0;

        int required = map.size();

        int formed = 0;

        Map<Character, Integer> window = new HashMap<>();

        int minLength = Integer.MAX_VALUE;
        int start = 0;

        while (right < s.length()) {

            char ch = s.charAt(right);

            window.put(ch, window.getOrDefault(ch, 0) + 1);

            if (map.containsKey(ch) &&
                window.get(ch).intValue() == map.get(ch).intValue()) {

                formed++;
            }

            while (left <= right && formed == required) {

                if (right - left + 1 < minLength) {

                    minLength = right - left + 1;
                    start = left;
                }

                char remove = s.charAt(left);

                window.put(remove, window.get(remove) - 1);

                if (map.containsKey(remove) &&
                    window.get(remove) < map.get(remove)) {

                    formed--;
                }

                left++;
            }

            right++;
        }

        return minLength == Integer.MAX_VALUE
                ? ""
                : s.substring(start, start + minLength);
    }

    public static void main(String[] args) {

        String s = "ADOBECODEBANC";
        String t = "ABC";

        System.out.println(minWindow(s, t));
    }
}