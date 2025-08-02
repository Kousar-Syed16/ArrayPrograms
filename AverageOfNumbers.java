package com.codegnan.arrays;

import java.util.Scanner;

public class AverageOfNumbers {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the size of the array: ");
		int size = scanner.nextInt();
		double sum = 0;
		
		int[] a = new int[size];
		System.out.println("Enter the elements in the array: ");
		
		for (int i=0; i<size; i++) {
			a[i] = scanner.nextInt();
			sum += a[i];
		}
		double avg = sum/size;
		System.out.println("Sum of array is: "+sum);
		System.out.println("Average of array elements is: "+avg);
		scanner.close();
	}

}
