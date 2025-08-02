package com.codegnan.arrays;

public class LinearSearch {

    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] nums = { 10, 20, 70, 4, 8 };
        int target = 20;
        int result = linearSearch(nums, target); // Corrected method call
        System.out.println("Element found at index: " + result);
    }
}
