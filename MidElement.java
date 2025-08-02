package com.codegnan.arrays;

public class MidElement {
	
	public static int[] midElement(int[] a, int[] b) {
		int[] result = new int[2];
		result[0] = a[1];
		result[1] = b[1];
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
		int[] arr1 = midElement(new int[] {2,3,4}, new int[] {4,2,1});
		int[] arr2 = midElement(new int[] {1,2,3}, new int[] {6,7,8});
		int[] arr3 = midElement(new int[] {9,0,2}, new int[] {4,8,7});
		printArray(arr1);
		printArray(arr2);
		printArray(arr3);	
	}
}
