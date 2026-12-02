package org.example.practice;

import java.util.Arrays;

public class ReverseOnlyVowels {
    public static void main(String[] args) {
        String input = "Hello";
        String vowelsAsString = "aeiouAEIOU";
        char [] inputArray = input.toCharArray();
        int left = 0;
        int right= inputArray.length-1;
        while ( left<right){

            if(vowelsAsString.indexOf(inputArray[left])==-1){
                left++;

            } else if (vowelsAsString.indexOf(inputArray[right])==-1) {
                right--;

            }
            else{
                char temp;
                temp = inputArray[left];
                inputArray[left]= inputArray[right];
                inputArray[right] = temp;
                left++;
                right--;
            }
            System.out.println(Arrays.toString(inputArray));
        }
    }
}
