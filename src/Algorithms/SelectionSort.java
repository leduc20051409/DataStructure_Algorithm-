package Algorithms;

import java.util.LinkedList;
import java.util.Queue;

public class SelectionSort {
	public static void selectionSort(int[] nums) {
		int n = nums.length;
		for (int i = 0; i < n - 1; i++) {
			int min = i;
			for (int j = i + 1; j < n; j++) {
				if (nums[j] < nums[min]) {
					min = j;
				}
			}
			int temp = nums[min];
			nums[min] = nums[i];
			nums[i] = temp;
		}
	}

	public static void printArr(int[] nums) {
		int n = nums.length;
		for (int i = 0; i < n; i++) {
			System.out.print(nums[i] + " ");
		}
		System.out.println();
	}

	public static void main(String[] args) {
		int[] nums = { 1, 3, 2, 7, 5, 8, 9 };
		printArr(nums);
		selectionSort(nums);
		printArr(nums);

	}
}
