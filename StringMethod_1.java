package com.codegnan.arrays;

public class StringMethod_1 {

	public static void main(String[] args) {
		 String original = "  Hello World!  ";
	        String compare = "hello world!";

	        // 1. length()
	        System.out.println("Length: " + original.length());

	        // 2. trim()
	        String trimmed = original.trim();
	        System.out.println("Trimmed: '" + trimmed + "'");

	        // 3. toLowerCase() and toUpperCase()
	        System.out.println("Lowercase: " + trimmed.toLowerCase());
	        System.out.println("Uppercase: " + trimmed.toUpperCase());

	        // 4. charAt()
	        System.out.println("Character at index 1: " + trimmed.charAt(1));

	        // 5. substring()
	        System.out.println("Substring (0 to 5): " + trimmed.substring(0, 5));

	        // 6. equals() and equalsIgnoreCase()
	        System.out.println("Equals exact: " + trimmed.equals(compare));
	        System.out.println("Equals ignoring case: " + trimmed.equalsIgnoreCase(compare));

	        // 7. contains()
	        System.out.println("Contains 'World': " + trimmed.contains("World"));

	        // 8. replace()
	        String replaced = trimmed.replace('o', '0');
	        System.out.println("Replaced 'o' with '0': " + replaced);

	}

}
