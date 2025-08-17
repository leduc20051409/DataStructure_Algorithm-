package Excercise;

import java.util.*;

public class Test_3 {
    public int singleNumber(int[] nums) {
        if (nums.length == 1) {
            return nums[0];
        }
        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        for (int key : map.keySet()) {
            if (map.get(key) == 1) {
                return key;
            }
        }
        return 0;
    }

    public boolean isPerfectSquare(int num) {
        int left = 0;
        int right = num;
        while (left <= right) {
            double mid = (left + right) / 2;
            if (mid * mid == num) {
                return true;
            } else if (mid * mid > num) {
                right = (int) mid - 1;
            } else {
                left = (int) mid + 1;
            }
        }
        return false;
    }

    public boolean judgeSquareSum(int c) {
        long left = 0, right = (long) Math.sqrt(c);
        while (left <= right) {
            if (left * left + right * right == c)
                return true;
            else if (left * left + right * right > c)
                right--;
            else
                left++;
        }
        return false;
    }

    // this method can be improved
    public int findDuplicate(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i])) {
                return nums[i];
            }
            map.put(nums[i], i);
        }
        return -1;
    }

    public int longestConsecutive(int[] nums) {
//        @ copy from LeetCode
//        if (nums.length == 0) {
//            return 0;
//        }
//        HashSet<Integer> set = new HashSet<>();
//        for (int num : nums) {
//            set.add(num);
//        }
//        int maxLength = 0;
//        for (int num : set) {
//            if (!set.contains(num - 1)) {
//                int currentNum = num;
//                int currentLength = 1;
//
//                while (set.contains(currentNum + 1)) {
//                    currentNum++;
//                    currentLength++;
//                }
//                maxLength = Math.max(maxLength, currentLength);
//            }
//        }
//        return maxLength;
        if (nums.length == 0)
            return 0;
        if (nums.length == 1)
            return 1;
        Arrays.sort(nums);
        int count = 1;
        int maxLength = 0;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[i - 1]) {// avoid duplicate number
                if (nums[i] - nums[i - 1] == 1) {
                    count++;
                } else {
                    maxLength = Math.max(maxLength, count);
                    count = 1;
                }
            }
        }
        maxLength = Math.max(maxLength, count);
        return maxLength;
    }

    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;
        int left = 0, right = m * n - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            int mid_val = matrix[mid / n][mid % n];

            if (mid_val == target)
                return true;
            else if (mid_val < target)
                left = mid + 1;
            else
                right = mid - 1;
        }
        return false;
    }

    public int[] dailyTemperatures(int[] temperatures) {
        int[] result = new int[temperatures.length];
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < temperatures.length; i++) {
            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                result[stack.peek()] = i - stack.pop();
            }
            stack.push(i);
        }
        return result;
    }

    public void reverseString(char[] s) {
        int left = 0, right = s.length - 1;
        while (left < right) {
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;
            left++;
            right--;
        }
    }

    public int longestPalindrome(String s) {
        HashSet<Character> set = new HashSet<>();
        int maxLength = 0;
        for (char c : s.toCharArray()) {
            if (set.contains(c)) {
                set.remove(c);
                maxLength += 2;
            } else {
                set.add(c);
            }
        }
        if (!set.isEmpty()) {
            maxLength++;
        }
        return maxLength;
    }

    public boolean validPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return isPalindrome(s, left + 1, right) || isPalindrome(s, left, right - 1);
            }
            left++;
            right--;
        }

        return true;
    }

    private boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public int maximumSum(int[] arr, int k) {
        int left = 0;
        int right = 0;
        int sum = 0;
        int maxSum = 0;
        for (int i = 0; i < k; i++) {
            sum += arr[i];
        }
        while (right < arr.length - 1) {
            sum = sum - arr[left];
            left++;
            right++;
            sum = sum + arr[right];
            maxSum = Math.max(maxSum, sum);
        }
        return maxSum;
    }

    public double findMaxAverage(int[] nums, int k) {
        int left = 0;
        int right = k - 1;
        double maxSum = 0;
        double sum = 0;
        for (int i = 0; i < k; i++) {
            sum += nums[i];
        }
        maxSum = sum;
        while (right < nums.length - 1) {
            sum -= nums[left];
            left++;
            right++;
            sum += nums[right];
            maxSum = Math.max(maxSum, sum);
        }
        return maxSum / k;
    }

    public static void main(String[] args) {
        Test_3 test = new Test_3();
        int[] nums = {3, 3, 4, 3, 0};
        int[] nums2 = {5};
        char[] s = {'h', 'e', 'l', 'l', 'o'};
        String temp = "abca";
        System.out.println(test.findMaxAverage(nums, 3));

    }
}
