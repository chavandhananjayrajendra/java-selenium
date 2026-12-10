package org.example.practice;


import java.util.*;

public class FirstNonRepeating {

    public static void main(String[] args) {

        String str = "swiss";

        Map<Character, Integer> map = new HashMap<>();

        // Step 1: Count character frequency
        for (char ch : str.toCharArray()) {

            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Step 2: Find first non-repeating character
        for (char ch : str.toCharArray()) {

            if (map.get(ch) == 1) {

                System.out.println("First non-repeating character: " + ch);

                break;
            }
        }
    }
}