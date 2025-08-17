package Algorithms;

public class InsertionSort {
	public static void insertSort(int[] nums) {
		int n = nums.length;
		for (int i = 1; i < n; i++) {
			int temp = nums[i];
			int j = i - 1;
			while (j >= 0 && nums[j] > temp) {
				nums[j + 1] = nums[j];
				j = j - 1;
			}
			nums[j + 1] = temp;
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
		int[] nums = { 1, 8, 4, 3, 5, 9 };
		printArr(nums);
		insertSort(nums);
		printArr(nums);
	}
}
