package com.codegnan.arrays;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

//		String[] fruits = {"apple", "banana", "kiwi", "grape", "orange"};
//		fruits[0] = "apple";
//		fruits[1]= "banana";
//		fruits[2] = "kiwi";
//		fruits[3] = "grape";
//		fruits[4] = "orange";
//		for (int i =0; i < fruits.length; i++) {
//		System.out.println(fruits[i]);
//		}
//		int[] a = {4, 3, 6, 7, 8};
//		for(int b: a) {
//			System.out.println(b);
		
//		Same program using Scanner class
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the Array Size: ");
		int size = scanner.nextInt();
		
		String[] names = new String[size];
		System.out.println("Enter the Elements in Array: ");
		
		for (int i = 0; i < size; i++) {
			System.out.println("Element at index: "+i+ " : ");
			names[i] = scanner.next();
		}
		System.out.println("Printing Elements in Array");
		
		for(String name: names) {
			System.out.println(name);
		}
		scanner.close();
	}
}

