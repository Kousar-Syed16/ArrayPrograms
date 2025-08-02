package com.codegnan.arrays;

import java.util.Scanner;

public class SumOfNumbers {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the size of the array: ");
		int size = scanner.nextInt();
		int sum = 0;
		int[] a = new int[size];
		System.out.println("Enter the elements in the array: ");
		
		for (int i=0; i<size; i++) {
			System.out.println("Element at index "+i+" : ");
			a[i] = scanner.nextInt();
			sum += a[i];
		}
		System.out.println("Printing elements in the array: ");
		for (int b:a) {
			System.out.println(b);
		}
		System.out.println("Sum of array is: "+sum);
		scanner.close();
	}

}

/* int[] numbers = {10,20,15,25,30};
 * int sum=0;
 * for(int i=0;i<numbers.length;i++) {
 * 	sum+=numbers[i];
 * }
 */

