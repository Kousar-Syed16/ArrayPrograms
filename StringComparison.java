package com.codegnan.arrays;

public class StringComparison {

	public static void main(String[] args) {
		String s1 = new String("bhaskar");
		String s2 = new String("bhaskar");
		String s3="bhaskar";
		String s4="bhaskar";
		System.out.println(s1==s2);
		System.out.println(s2==s3);
		System.out.println(s3==s4);

		System.out.println(s1.equals(s2));
		System.out.println(s3.equals(s4));
	}

}
