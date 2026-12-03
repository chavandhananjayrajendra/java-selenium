package org.example.practice;

public class ReplaceVowelsWithX {
    public static void main(String[] args) {

        String input = "Adbfe";
input = input.toLowerCase();
StringBuilder result = new StringBuilder();
    for(char currentChar: input.toCharArray()){
        if(currentChar=='a'||currentChar=='e'||currentChar=='i'||currentChar=='o'||currentChar=='u'){
             result.append('x');
        }
        else {
            result.append(currentChar);

        }

    }
        System.out.println("Resulted Output :" +result.toString());
    }
}
