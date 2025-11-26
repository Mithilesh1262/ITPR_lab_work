package com.labwork2;
import java.util.Scanner;

public class GreatestNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Scanner for input
        int[] arr = new int[15]; // Array to store 15 numbers

        System.out.println("Enter 15 numbers:");
        for (int i = 0; i < 15; i++) {
            arr[i] = sc.nextInt(); // Input each number
        }

        int max = arr[0]; // Assume first number is the greatest initially

        for (int i = 1; i < 15; i++) {
            if (arr[i] > max) { // Compare with current max
                max = arr[i]; // Update max if current number is greater
            }
        }

        System.out.println("Greatest number is: " + max); // Display result
    }
}
