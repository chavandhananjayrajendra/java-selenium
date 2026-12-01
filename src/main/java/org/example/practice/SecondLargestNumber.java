package org.example.practice;

public class SecondLargestNumber {
    public static void main(String[] args) {
        int []a = {1,2,4,5,6,8};
        int largest = Integer.MIN_VALUE;
        int secondlargest = Integer.MIN_VALUE;
        for(int no : a){
            if(no>largest){
                secondlargest= largest;
                largest = no;
            }
            else if(no>secondlargest && no!=largest){
                secondlargest=no;

            }



        }
        System.out.println("Second Largest Number: "+secondlargest);
    }
}
