package com.codegnan.arrays;

public class StringBridgeMethods {

	public static void main(String[] args) {
		 // Creating strings
        String original = "  Java Programming Language  ";
        String another = "java programming language";

        // Important String methods
        System.out.println("Original String: \"" + original + "\"");

        // 1. trim(): Removes leading and trailing spaces
        String trimmed = original.trim();
        System.out.println("After trim(): \"" + trimmed + "\"");

        // 2. toLowerCase() and toUpperCase()
        System.out.println("toLowerCase(): " + trimmed.toLowerCase());
        System.out.println("toUpperCase(): " + trimmed.toUpperCase());

        // 3. equals() and equalsIgnoreCase()
        System.out.println("equals(): " + trimmed.equals(another));
        System.out.println("equalsIgnoreCase(): " + trimmed.equalsIgnoreCase(another));

        // 4. length(): Length of the string
        System.out.println("Length: " + trimmed.length());

        // 5. charAt(): Character at a specific index
        System.out.println("Character at index 5: " + trimmed.charAt(5));

        // 6. substring(): Extract part of the string
        System.out.println("Substring (5 to 16): " + trimmed.substring(5, 16));

        // 7. indexOf(): Find the position of a substring
        System.out.println("Index of 'Language': " + trimmed.indexOf("Language"));

        // 8. contains(): Check if a string contains another
        System.out.println("Contains 'Programming'? " + trimmed.contains("Programming"));

        // 9. replace(): Replace characters or words
        System.out.println("Replace 'Java' with 'Python': " + trimmed.replace("Java", "Python"));

        // 10. split(): Split string into array
        String[] words = trimmed.split(" ");
        System.out.print("Split result: ");
        for (String word : words) {
            System.out.print("[" + word + "] ");
        }
	}

}
