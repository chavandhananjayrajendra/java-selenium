package org.example.practice;

public class FindLastWordInAString {

    public static void main(String[] args) {
        String s1 = "Dhananjay Rajendra Chavan";

        char []input = s1.toCharArray();
        int count = 0;
        for(int i =input.length-1;i>=0;i--){

            if(input[i]!=' '){

                count = count+1;
            }
            else{
                System.out.println("Length of Last Word of a String is : "+count);
                break;
            }

        }

    }
}
