package Excercise;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class Test {
	public int[] twoSum(int[] nums, int target) {
		int[] result = new int[2];
		Map<Integer, Integer> map = new HashMap<Integer, Integer>();
		for (int i = 0; i < nums.length; i++) {
			if(map.containsKey(target - nums[i])) {
				return new int[]{map.get(target - nums[i]), i};
			}
			map.put(nums[i], i);
		}
		return new int[0];
	}

	public boolean PalindromeNumber(int x) {
		String palindrome = Integer.toString(x);
		int left = 0;
		int right = palindrome.length() - 1;

		while (left < right) {
			if (palindrome.charAt(left) != palindrome.charAt(right)) {
				return false;
			}

			left++;
			right--;
		}

		return true;
	}

	public boolean isAnagram(String s, String t) {
		if (s.length() != t.length()) {
			return false;
		}
		HashMap<Character, Integer> countS = new HashMap<Character, Integer>();
		HashMap<Character, Integer> countT = new HashMap<Character, Integer>();
		for (int i = 0; i < s.length(); i++) {
			countS.put(s.charAt(i), countS.getOrDefault(s.charAt(i), 0) + 1);
			countT.put(t.charAt(i), countT.getOrDefault(t.charAt(i), 0) + 1);
		}

		return countS.equals(countT);
	}

	public boolean isValid(String s) {
		Stack<Character> stack = new Stack<Character>();
		char[] chars = s.toCharArray();
		for (char c : chars) {
			if (c == '(') {
				stack.push(')');
			} else if (c == '[') {
				stack.push(']');
			} else if (c == '{') {
				stack.push('}');
			} else if (stack.isEmpty() || stack.pop() != c) {
				return false;
			}
		}
		return stack.isEmpty();
	}

	public int removeElement(int[] nums, int val) {
		int n = nums.length;
		int index = 0;
		for (int i = 0; i < n; i++) {
			if (nums[i] != val) {
				nums[index] = nums[i];
				index++;
			}
		}
		return index;
	}

	public int strStr(String haystack, String needle) {
		int result = haystack.indexOf(needle);
		return result;
	}

	public int removeDuplicates(int[] nums) {
		int n = nums.length;
		int index = 1;
		for (int i = 1; i < n; i++) {
			if (nums[i - 1] != nums[i]) {
				nums[index] = nums[i];
				index++;
			}
		}
		return index;
	}

	public int romanToInt(String s) {
		HashMap<Character, Integer> map = new HashMap<Character, Integer>();
		map.put('I', 1);
		map.put('V', 5);
		map.put('X', 10);
		map.put('L', 50);
		map.put('C', 100);
		map.put('D', 500);
		map.put('M', 1000);
		int ans = 0;
		for (int i = s.length() - 1; i >= 0; i--) {
			if (i < s.length() - 1 && map.get(s.charAt(i)) < map.get(s.charAt(i + 1))) {
				ans -= map.get(s.charAt(i));
			} else {
				ans += map.get(s.charAt(i));
			}
		}
		return ans;
	}

	public int lengthOfLastWord(String s) {
		String[] words = s.split(" ");
		int lastLength = words[words.length - 1].length();
		return lastLength;
	}

	public boolean isPalindrome(String s) {
	    if (s == null || s.trim().isEmpty()) {
	        return true;
	    }

	    int left = 0;
	    int right = s.length() - 1;
	    s = s.toLowerCase();

	    while (left < right) {
	        char leftChar = s.charAt(left);
	        char rightChar = s.charAt(right);

	        if (!Character.isLetterOrDigit(leftChar)) {
	            left++;
	        } else if (!Character.isLetterOrDigit(rightChar)) {
	            right--;
	        } else {
	            if (leftChar != rightChar) {
	                return false;
	            }
	            left++;
	            right--;
	        }
	    }

	    return true;
	}


	public void stringValid(String s) {
		String[] words = s.split("[ ,:]");
		StringBuilder newString = new StringBuilder();
		for (String word : words) {
			newString.append(word);
		}
		System.out.println(newString);
	}

	public static void main(String[] args) {
		int[] nums = { 0, 0, 1, 1, 1, 2, 2, 3, 3, 4 };
		String s = "A man, a plan, a canal: Panama";
		String t = "race a car";
		Test test = new Test();
		System.out.println(test.isPalindrome(s));
		test.stringValid(s);
	}
}
