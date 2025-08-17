package Algorithms;

public class MergeTwoSorted {
	public static int[] mergeTwo(int[] arr1, int[] arr2, int n, int m) {
		int[] result = new int[n + m];
		int i = 0;// traverse arr1
		int j = 0;// traverse arr2
		int k = 0;// traverse result

		while (i < n && j < m) {
			if (arr1[i] < arr2[j]) {
				result[k++] = arr1[i++];
			} else {
				result[k++] = arr2[j++];
			}
		}

		while (i < n) {
			result[k++] = arr1[i++];
		}
		
		while (j < m) {
			result[k++] = arr2[j++];
		}
		return result;
	}

	public static void printArr(int[] nums) {
		int n = nums.length;
		for (int i = 0; i < n; i++) {
			System.out.print(nums[i] + " ");
		}
		System.out.println();
	}

	public static void main(String[] args) {
		int[] arr1 = { 1, 5, 7, 13, 25, 29 };
		int[] arr2 = { 3, 6, 8, 12, 34, 23, 56 };
		printArr(arr1);
		printArr(arr2);
		int[] result = mergeTwo(arr1, arr2, arr1.length, arr2.length);
		printArr(result);
	}
}
