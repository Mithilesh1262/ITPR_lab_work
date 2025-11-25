package com.labwork;

import java.util.Scanner;

public class Operations {
    int a, b;

    Operations(int x, int y) {
        a = x;
        b = y;
    }

    void calculate() {
        System.out.println("Addition: " + (a + b));
        System.out.println("Difference: " + (a - b));
        System.out.println("Product: " + (a * b));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int x = sc.nextInt();
        System.out.print("Enter second number: ");
        int y = sc.nextInt();

        Operations op = new Operations(x, y);
        op.calculate();
    }
}
