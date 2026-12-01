package org.example.practice;

import java.util.Arrays;

public class ReverseOnlyLetters {

    public static void main(String[] args) {

        String input ="1dh2";
        char[] inputArray = input.toCharArray();
        int begin = 0;
        int end = input.length()-1;
        while(begin<end){
            if(!Character.isLetter(inputArray[begin])){
                begin++;
            }
            else if(!Character.isLetter(inputArray[end])){
                end--;
            }
            else{
                char temp;
                temp = inputArray[begin];
                inputArray[begin] = inputArray[end];
                inputArray[end] = temp;
                begin++;
                end--;
            }


        }
        System.out.println(Arrays.toString(inputArray));
    }
}
