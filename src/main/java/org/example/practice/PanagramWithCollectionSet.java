package org.example.practice;

import java.util.HashSet;

public class PanagramWithCollectionSet {

    public static void main(String[] args) {
        String input = "the quick brown fox jumps over the lazy dog";
        boolean panagramCheck = checkPanagram(input);
        if(panagramCheck){
            System.out.println("String is Panagram");
        }
        else {
            System.out.println("String is not Panagram");
        }

    }

    private static boolean checkPanagram(String input) {

         HashSet<Character> inputChar = new HashSet<Character>();  //Hashset is used to store all the string.
         char[] letter = input.toCharArray();
         for(char c: letter){

             if(Character.isLetter(c)){
                 inputChar.add(c);
             }

         }
         if(inputChar.size()==26){
             return true;
         }
          return false;
    }
}
