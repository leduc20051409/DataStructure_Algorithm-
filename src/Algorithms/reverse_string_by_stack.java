package Algorithms;

import java.util.Scanner;
import java.util.Stack;

public class reverse_string_by_stack {
	public static String reverse(String s) {
		Stack<Character> stack = new Stack<Character>();
		char[] chars = s.toCharArray();
		for(char c:chars) {
			stack.push(c);
		}
		for(int i = 0; i < s.length(); i++) {
			chars[i] = stack.pop();
		}
		return new String(chars);
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		System.out.println(reverse(str));
	}
}
