package com.codegnan.arrays;

public class PrimeArray {
	
	public static boolean primeArray(int num) {
		if(num<=1) {
			return false;
		}if(num==2) {
			return true;
		}for(int i=2; i<= Math.sqrt(num); i++) {
			if(num%i==0) {
				return false;
			}
		}
		return true;
		
	}
	public static void main(String[] args) {
		int[] arrs = {1,4,3,6,7,8,9,12,93,4};
		System.out.println("Prime numbers in the array: ");
		for(int arr:arrs) {
			if(primeArray(arr)) {
				System.out.print(arr+" ");
			}
		}
		System.out.println();
	}

}
