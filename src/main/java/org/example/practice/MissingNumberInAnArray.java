package org.example.practice;

public class MissingNumberInAnArray {
    public static void main(String[] args) {
        int a[] ={1,2,4,5,6};
       int missingNo = 0;

       for(int no: a){
           missingNo = missingNo^no;

       }
       for(int i =0;i<=6;i++){
           missingNo= missingNo ^ i;

       }
        System.out.println(missingNo);
    }
}
