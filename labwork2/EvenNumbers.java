package com.labwork2;
import java.util.Scanner;

public class EvenNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Scanner for input
        int[] numbers = new int[20]; // Array to store 20 numbers

        System.out.println("Enter 20 numbers:");
        for (int i = 0; i < 20; i++) {
            numbers[i] = sc.nextInt(); // Input each number
        }

        System.out.println("Even numbers are:");
        for (int num : numbers) {
            if (num % 2 == 0) { // Check if number is even
                System.out.print(num + " "); // Print even number
            }
        }
    }
}

