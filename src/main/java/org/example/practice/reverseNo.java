package org.example.practice;

import java.util.Scanner;

public class reverseNo {
    static int lastDigit;
    static int reverseNo;

    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);


        System.out.println("Enter the Number:");

        int number = sc.nextInt();
        while (number !=0){

            lastDigit = number %10;
            reverseNo = reverseNo*10+ lastDigit;
            number = number/10;



        }
        System.out.println(reverseNo);
    }
}
