package com.labwork2;
import java.util.Scanner;
import java.util.Arrays; // Import Arrays class for sorting

public class AcendingOrder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Scanner for input
        int[] arr = new int[10]; // Array to store 10 numbers

        System.out.println("Enter 10 numbers:");
        for (int i = 0; i < 10; i++) {
            arr[i] = sc.nextInt(); // Input each number
        }

        Arrays.sort(arr); // Sort array in ascending order

        System.out.println("Numbers in ascending order:");
        for (int num : arr) {
            System.out.print(num + " "); // Print sorted numbers
        }
    }

}
