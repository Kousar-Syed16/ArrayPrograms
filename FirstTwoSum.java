package com.codegnan.arrays;

public class FirstTwoSum {
	
	public static int firstTwoSum(int[] arr) {
		if(arr==null||arr.length==0) {
			return 0;
		} else {
			if(arr.length==1) {
				return arr[0];
			} else {
				return arr[0]+arr[1];
			}
		}
	}

	public static void main(String[] args) {
		int[] arr1 = {1, 6, 7};
		System.out.println("Sum: "+firstTwoSum(arr1));
		int[] arr2 = {16, 4};
		System.out.println("Sum: "+firstTwoSum(arr2));
		int[] arr3 = {};
		System.out.println("Sum: "+firstTwoSum(arr3));
		int[] arr4 = {1};
		System.out.println("Sum: "+firstTwoSum(arr4));
	}

}
