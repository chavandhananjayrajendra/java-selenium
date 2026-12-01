package org.example.practice;

import java.math.BigInteger;

public class FactorialofALargeNo {

    public static void main(String[] args) {

        int number = 5;
        BigInteger result = BigInteger.ONE;
        for(int i =1;i<=number;i++){

            result=result.multiply(BigInteger.valueOf(i));

        }
        System.out.println(result);
    }
}
