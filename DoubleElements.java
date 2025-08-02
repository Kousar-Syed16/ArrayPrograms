package com.codegnan.arrays;

public class DoubleElements {
	
	public static int[] doubleElement(int[] num) {
		int[] result = new int[num.length*2];
		result[result.length-1] = num[num.length-1];
		return result;
	}
	
	public static void printArray(int[] arr) {
		System.out.print("[");
		for(int i=0; i<arr.length; i++) {
			System.out.print(arr[i]);
			if(i<arr.length-1) {
				System.out.print(",");
			}
		}
		System.out.println("]");
	}

	public static void main(String[] args) {
		int[] arr1 = doubleElement(new int[] {1,2,3});
		int[] arr2 = doubleElement(new int[] {1,2});
		int[] arr3 = doubleElement(new int[] {3});
		int[] arr4 = doubleElement(new int[] {1,2,3,8,9});
		printArray(arr1);
		printArray(arr2);
		printArray(arr3);
		printArray(arr4);
	}
}
