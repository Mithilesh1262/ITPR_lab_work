package com.labwork;

import java.util.Scanner;

public class SimpleInterest {
    double principal, rate, time;

    SimpleInterest(double p, double r, double t) {
        principal = p;
        rate = r;
        time = t;
    }

    double calculateInterest() {
        return (principal * rate * time) / 100;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Principal: ");
        double p = sc.nextDouble();
        System.out.print("Enter Rate of Interest: ");
        double r = sc.nextDouble();
        System.out.print("Enter Time (in years): ");
        double t = sc.nextDouble();

        SimpleInterest si = new SimpleInterest(p, r, t);
        System.out.println("Simple Interest: " + si.calculateInterest());
    }
}
