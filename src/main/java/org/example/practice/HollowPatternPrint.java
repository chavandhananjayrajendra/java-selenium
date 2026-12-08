package org.example.practice;

public class HollowPatternPrint {

    public static void main(String[] args) {
        int totalNoofRows = 5;

        for(int i =1;i<=totalNoofRows;i++){

            for(int j=1;j<=i;j++){

                if(j==1||j==i||i==totalNoofRows){
                System.out.print(j);}
                else {
                    System.out.print(" ");
                }
            }
            System.out.println(" ");   // moving cursor on new line
        }
    }
}
