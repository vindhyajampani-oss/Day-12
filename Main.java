package com.codegnan.arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int[] a;          // just declared
        int[] b = new int[5]; // array of size 5 created

        // Example: storing values in array b
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 5 numbers:");
        for (int i = 0; i < b.length; i++) {
            b[i] = sc.nextInt();
        }

        // Printing values
        System.out.println("You entered:");
        for (int i = 0; i < b.length; i++) {
            System.out.print(b[i] + " ");
        }
    }
}
