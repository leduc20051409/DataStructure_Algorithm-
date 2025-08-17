package Algorithms;

import java.util.Scanner;

public class BinarySearch {
	public static int binarySearch(int[] nums, int key) {
		int low = 0;
		int high = nums.length - 1;
		while(low <= high) {
			int mid = (high + low) / 2;
			if(nums[mid] == key) {
				return mid;
			}
			else if(key < nums[mid]) {
				high = mid - 1;
			}
			else {
				low = mid + 1;
			}
		}
		return -1;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int key = sc.nextInt();
		int[] nums = new int[n];
		for(int i = 0; i < n; i++) {
			nums[i] = sc.nextInt();
		}
		System.out.println(binarySearch(nums, key));
	}
}
