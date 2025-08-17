package Data_structures.LinkedList;

public class CircularSingleLinkedList {
	private ListNode last;
	private int length;

	private class ListNode {
		private int data;
		private ListNode next;

		public ListNode(int data) {
			this.data = data;
			this.next = null;
		}
	}

	public CircularSingleLinkedList() {
		this.last = null;
		this.length = 0;
	}

	public int length() {
		return length;
	}

	public boolean isEmty() {
		return length == 0;
	}

	public void display() {
		if (last == null) {
			return;
		} else {
			ListNode first = last.next;
			while (first != last) {
				System.out.printf(first.data + " ");
				first = first.next;
			}
			System.out.println(last.data + " ");
		}
	}

	public void insertFirst(int value) {
		ListNode temp = new ListNode(value);
		if (last == null) {
			last = temp;
		} else {
			temp.next = last.next;
		}
		last.next = temp;
		length++;
	}
	public void insertLast(int value) {
		ListNode temp = new ListNode(value);
		if (last == null) {
			last = temp;
			last.next = last;
		} else {
			temp.next = last.next;
			last.next = temp;
			last = temp;
		}
		length++;
	}

	public static void main(String[] args) {
		CircularSingleLinkedList csll = new CircularSingleLinkedList();
		csll.insertFirst(3);
		csll.insertFirst(2);
		csll.insertFirst(8);
		csll.display();
	}
}
