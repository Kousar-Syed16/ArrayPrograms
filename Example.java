package com.codegnan.arrays;

public class Example {

	public static void main(String[] args) {
		
		int[][] a = new int[4][4];
		int k = 0;
		
		for(int i=0;i<4;i++) {
			for(int j=0;j<=i;j++) {
				a[i][j] = k;
				k++;
			}
		}
		for(int i=0;i<4;i++) {
			for (int j=0;j<=i;j++) {
				System.out.print(a[i][j]+ " ");
			}
			System.out.println();
		}

	}

}
