package org.example.practice;

public class PrintEvenWordsFromAString {

    public static void main(String[] args) {
        String Input = "Dhananjay Rajendra Cha";
        String []words = Input.split(" ");
        for (String word: words){

            if(word.length()%2==0){
                System.out.println(word);
            }
        }

    }
}
