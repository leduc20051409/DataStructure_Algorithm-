package Excercise;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Test_2 {
	public void weirdAlgorithm(int n) {
		if (n <= 0) {
			throw new IllegalArgumentException(n + " is invalid");
		}
		System.out.print(n);
		while (n != 1) {
			if (n % 2 == 0) {
				n = n / 2;
			} else {
				n = n * 3 + 1;
			}
			System.out.print("-->" + n);
		}
	}

	public int maxProfit(int[] prices) {
		int left = 0;
		int right = 1;
		int profit = 0;
		while (right < prices.length) {
			if (prices[left] < prices[right]) {
				profit = Math.max(profit, prices[right] - prices[left]);
			} else {
				left = right;
			}
			right++;
		}
		return profit;
	}

	public int[] twoSum(int[] numbers, int target) {
		int left = 0;
		int right = numbers.length - 1;
		int[] result = new int[2];
		while (left < right) {
			int current = numbers[left] + numbers[right];
			if (current == target) {
				result[0] = left + 1;
				result[1] = right + 1;
			}
			if (current > target) {
				right--;
			} else {
				left++;
			}
		}
		return result;
	}

	public List<List<Integer>> threeSum(int[] nums) {
		int target = 0;
		Arrays.sort(nums);
		Set<List<Integer>> s = new HashSet<List<Integer>>();
		List<List<Integer>> output = new ArrayList<List<Integer>>();
		for (int i = 0; i < nums.length; i++) {
			int j = i + 1;
			int k = nums.length - 1;
			while (j < k) {
				int sum = nums[i] + nums[j] + nums[k];
				if (sum == target) {
					s.add(Arrays.asList(nums[i], nums[j], nums[k]));
					j++;
					k--;
				}
				if (sum < target) {
					j++;
				} else {
					k--;
				}
			}
		}
		output.addAll(s);
		return output;
	}

	public String listToString(List<List<Integer>> list) {
		StringBuilder sb = new StringBuilder();
		for (List<Integer> triplet : list) {
			sb.append(triplet.toString() + " ");
		}
		return sb.toString();
	}

	public int missingNumber(int[] nums) {
		int sum2 = 0;
		int range = nums.length;
		int sum1 = range * (range + 1) / 2;
		for (int ele : nums) {
			sum2 += ele;
		}
		return sum1 - sum2;
	}

	public int[] intersection(int[] nums1, int[] nums2) {
		HashSet<Integer> set1 = new HashSet<Integer>();
		HashSet<Integer> set = new HashSet<Integer>();

		for (int ele : nums1) {
			set1.add(ele);
		}
		for (int ele : nums2) {
			if (set1.contains(ele)) {
				set.add(ele);
			}
		}

		int lengthInsert = set.size();
		int index = 0;
		int[] result = new int[lengthInsert];
		for (int ele : set) {
			result[index] = ele;
			index++;
		}
		return result;
	}

	public void moveZeroes(int[] nums) {
		int index = 0;
		for (int i = 0; i < nums.length; i++) {
			if (nums[i] != 0) {
				nums[index] = nums[i];
				index++;
			}
		}
		for (int i = index; i < nums.length; i++) {
			nums[i] = 0;
		}

	}

	public boolean isHappy(int n) {
		int slow = n;
		int fast = n;

		do {
			slow = square(slow);
			fast = square(square(fast));
		} while (slow != fast);

		return slow == 1;
	}

	private int square(int n) {
		int sum = 0;
		while (n != 0) {
			sum += Math.pow(n % 10, 2);
			n /= 10;
		}
		return sum;
	}

	public int mySqrt(int x) {
		if (x == 0 || x == 1) {
			return x;
		}
		// using binary search
		int start = 0;
		int end = x;
		while (start <= end) {
			int mid = start + (end - start) / 2;
			if ((long) mid * mid == x) {
				return mid;
			} else if ((long) mid * mid < (long) x) {
				start = mid + 1;
			} else {
				end = mid - 1;
			}
		}
		return end;
	}

	public boolean containsDuplicate(int[] nums) {
		HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
		for (int i = 0; i < nums.length; i++) {
			if (map.containsKey(nums[i])) {
				return true;
			}
			map.put(nums[i], i);
		}
		return false;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Test_2 test = new Test_2();
		int[] prices = { 1, -2, -1, 5, -6, 3 };
		int[] nums1 = { 4, 9, 5 };
		int[] nums2 = { 9, 4, 9, 8, 4 };
		int[] nums = { 1, 1, 1, 3, 3, 4, 3, 2, 4, 2 };
		List<List<Integer>> result = test.threeSum(prices);
		System.out.println(test.containsDuplicate(nums));
	}
}
