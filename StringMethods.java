package com.codegnan.arrays;

public class StringMethods {

	public static void main(String[] args) {
			
		String str1 = "Hello World!";
		String str2 = "hello world!";
		
		//charAt(int index) - Returns the char value at the specified index.
		System.out.println("Character at index 3: "+str1.charAt(3));
		System.out.println("Character at index 2: "+str2.charAt(2));
		
		//codePointAt(int index) - Returns the character (Unicode code point) at the specified index.
		System.out.println("Unicode point at index 2: "+str1.codePointAt(2));
		System.out.println("Unicode point at index 3: "+str2.codePointAt(3));
		
		//codePointBefore(int index) - Returns the character (Unicode code point) before the specified index.
		System.out.println("Unicode point before the index 4: "+str1.codePointBefore(4));
		System.out.println("Unicode point before the index 5: "+str2.codePointBefore(5));
		
		//codePointCount(int beginIndex, int endIndex) - Returns the number of Unicode code points in the specified text range of this String.
		System.out.println("Unicode code points the text: "+str1.codePointCount(0, 11));
		System.out.println("Unicode code points the text: "+str2.codePointCount(0, 11));
		
		//compareTo(String anotherString) - Compares two strings lexicographically.
		System.out.println("Comparing two strings: "+str1.compareTo(str2));
		System.out.println("Comparing two strings: "+str2.compareTo(str1));
		
		//compareToIgnoreCase(String str) - Compares two strings lexicographically, ignoring case differences.
		System.out.println("Compare to ignore case string: "+str1.compareToIgnoreCase(str2));
		System.out.println("Compare to ignore case string: "+str2.compareToIgnoreCase(str1));
		
		//concat(String str) - Concatenates the specified string to the end of this string.
		System.out.println("Concatenating two strings: "+str1.concat(str2));
		System.out.println("Concatenating two strings: "+str2.concat(str1));
		
		//contains(CharSequence s) - Returns true if and only if this string contains the specified sequence of char values.
		System.out.println("Contains: "+str1.contains(str2));
		System.out.println("Contains: "+str2.contains(str1));
		
		//contentEquals(CharSequence cs) - Compares this string to the specified CharSequence.
		System.out.println("Contents: "+str1.contentEquals(str2));
		System.out.println("Contents: "+str2.contentEquals(str1));
		
		//endsWith(String suffix) - Tests if this string ends with the specified suffix.
		System.out.println("Ends with: "+str1.endsWith(str2));
		System.out.println("Ends with: "+str2.endsWith(str1));
		
		//equals(Object anObject) - Compares this string to the specified object.
		System.out.println("Equals: "+str1.equals(str2));
		System.out.println("Equals: "+str2.equals(str1));
		
		//equalsIgnoreCase(String anotherString) - Compares this string to another string, ignoring case considerations.
		System.out.println("Equals ignoring: "+str1.equalsIgnoreCase(str2));
		System.out.println("Equals ignoring: "+str2.equalsIgnoreCase(str1));
		
		//
	}

}
