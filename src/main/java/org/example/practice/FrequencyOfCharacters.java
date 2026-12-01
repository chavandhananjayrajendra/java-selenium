package org.example.practice;

import java.util.HashMap;

public class FrequencyOfCharacters {
    public static void main(String[] args) {
        String s = "Dhananjay";
        char[] y = s.toCharArray();
        HashMap<Character,Integer> frequencycount = new HashMap<>();
        for (char x: y){
            frequencycount.put(x,frequencycount.getOrDefault(x,0)+1);
//            System.out.println(frequencycount)   ;
        }
       for(char c: frequencycount.keySet()){
           System.out.println(c + ":" +frequencycount.get(c));
       }

      }
}
