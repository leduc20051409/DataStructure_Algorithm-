package Algorithms;

public class MergeSort {
	public static void printArr(int[] nums) {
		int n = nums.length;
		for (int i = 0; i < n; i++) {
			System.out.print(nums[i] + " ");
		}
		System.out.println();
	}

	public static void sort(int[] arr, int[] temp, int low, int high) {
		if (low < high) {
			int mid = low + (high - low) / 2;
			sort(arr, temp, low, mid);
			sort(arr, temp, mid + 1, high);
			merge(arr, temp, low, mid, high);
		}
	}

	private static void merge(int[] arr, int[] temp, int low, int mid, int high) {
		for (int i = low; i <= high; i++) {
			temp[i] = arr[i];
		}
		int i = low;// traverse left sorted sub array
		int j = mid + 1;// traverse right sorted sub array
		int k = low;// merge both arrays

		while (i <= mid && j <= high) {
			if (temp[i] < temp[j]) {
				arr[k++] = temp[i++];
			} else {
				arr[k++] = temp[j++];
			}
		}

		while (i <= mid) {
			arr[k++] = temp[i++];
		}
	}

	public static void main(String[] args) {
		int[] nums = { 1, 4, 2, 45, 32, 12, 7 };
		sort(nums, new int[nums.length], 0, nums.length - 1);
		printArr(nums);
	}
}
