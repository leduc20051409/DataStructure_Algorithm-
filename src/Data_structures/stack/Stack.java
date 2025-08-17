package Data_structures.stack;

import java.util.EmptyStackException;

public class Stack {
	private ListNode top;
	private int length;

	private class ListNode {
		private int data;
		private ListNode next;

		public ListNode(int data) {
			this.data = data;
			this.next = null;
		}
	}

	public Stack() {
		this.top = null;
		this.length = 0;
	}

	public int length() {
		return length;
	}

	public boolean isEmty() {
		return length == 0;
	}
	public void push(int value) {
		ListNode temp = new ListNode(value);
		temp.next = top;
		top = temp;
		length++;
	}
	public int pop() {
		if(isEmty()) {
			throw new EmptyStackException();
		}
		
		int result = top.data;
		top = top.next;
		length--;
		return result;
	}
	public int peek() {
		if(isEmty()) {
			throw new EmptyStackException();
		}
		return top.data;
	}
	
	public static void main(String[] args) {
		Stack st = new Stack();
		st.push(4);
		st.push(2);
		st.push(9);
		System.out.println(st.peek());
		st.pop();
		System.out.println(st.peek());
	}
}
