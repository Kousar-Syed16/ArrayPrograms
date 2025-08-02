package com.codegnan.arrays;

public class FirstLastSame {

	public static boolean firstLast(int[] a,int[] b) {
		if(a==null||b==null||a.length==1||b.length==1) {
			return false;
		}
		return (a[0]==b[0]||a[a.length-1]==b[b.length-1]);
	}
	public static void main(String[] args) {
		int[][][] testCases = {
			{{1,2,3},{4,2,3}},
			{{4,5},{6,5}},
			{{9},{8}}
		};
		for(int i=0; i<testCases.length; i++) {
			int[] a=testCases[i][0];
			int[] b=testCases[i][1];
		boolean result = firstLast(a,b);
		System.out.println("First end check "+(i+1)+": "+result);
		}

	}

}
