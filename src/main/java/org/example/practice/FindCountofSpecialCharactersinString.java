package org.example.practice;

import java.util.HashMap;
import java.util.Map;

public class FindCountofSpecialCharactersinString {
    public static void main(String[] args) {
        String input = "abccd$#!!";

        char []string = input.toCharArray();
        Map<Character,Integer> CountChracters = new HashMap<>();
        for(char i : string){
            if  (!(i>='a'& i<='z')||(i>='A'&i<='Z')||(i>='0'& i<='9')||(i== ' ')){

                if(CountChracters.containsKey(i)){
                    CountChracters.put(i,CountChracters.get(i)+1);
                }
                else{
                    CountChracters.put(i,1);
                }
            }
        }
        System.out.println(CountChracters);
    }
}
