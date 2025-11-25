package com.labwork;
import java.util.Scanner;

	public class Cylinder {
	    double radius, height;

	    Cylinder(double r, double h) {
	        radius = r;
	        height = h;
	    }

	    double curvedSurfaceArea() {
	        return 2 * Math.PI * radius * height;
	    }

	    double totalSurfaceArea() {
	        return 2 * Math.PI * radius * (radius + height);
	    }

	    double volume() {
	        return Math.PI * radius * radius * height;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter radius: ");
	        double r = sc.nextDouble();
	        System.out.print("Enter height: ");
	        double h = sc.nextDouble();

	        Cylinder c = new Cylinder(r, h);
	        System.out.println("Curved Surface Area: " + c.curvedSurfaceArea());
	        System.out.println("Total Surface Area: " + c.totalSurfaceArea());
	        System.out.println("Volume: " + c.volume());
	    }
	}

