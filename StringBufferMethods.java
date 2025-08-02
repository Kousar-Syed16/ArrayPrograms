package com.codegnan.arrays;

public class StringBufferMethods {

	public static void main(String[] args) {
		 // Creating a StringBuffer object
        StringBuffer sb = new StringBuffer("Hello");

        // append() - adds text to the end
        sb.append(" World");
        System.out.println("After append: " + sb);

        // insert() - inserts text at specified index
        sb.insert(6, "Java ");
        System.out.println("After insert: " + sb);

        // replace() - replaces text from start index to end index (exclusive)
        sb.replace(6, 10, "Awesome");
        System.out.println("After replace: " + sb);

        // delete() - deletes characters from start index to end index (exclusive)
        sb.delete(6, 13);
        System.out.println("After delete: " + sb);

        // reverse() - reverses the content
        sb.reverse();
        System.out.println("After reverse: " + sb);

        // length() - returns current length of the buffer
        System.out.println("Length: " + sb.length());

        // capacity() - returns current capacity of the buffer
        System.out.println("Capacity: " + sb.capacity());

	}

}
