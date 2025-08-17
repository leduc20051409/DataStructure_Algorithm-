package Data_structures.LinkedList;


import java.util.NoSuchElementException;

public class DoubleLinkedList {
	private ListNode head;
	private ListNode tail;
	private int length;

	private class ListNode {
		private int data;
		private ListNode next;
		private ListNode previous;

		public ListNode(int data) {
			this.data = data;
			this.next = null;
			this.previous = null;
		}
	}

	public DoubleLinkedList() {
		this.head = null;
		this.tail = null;
		this.length = 0;
	}

	public boolean isEmty() {
		return length == 0;
	}

	public int length() {
		return length;
	}

	public void displayForward() {
		if (head == null) {
			return;
		}
		ListNode temp = head;
		while (temp != null) {
			System.out.printf(temp.data + "-->");
			temp = temp.next;
		}
		System.out.println("null");
	}

	public void displayBackward() {
		if (head == null) {
			return;
		}
		ListNode temp = tail;
		while (temp != null) {
			System.out.printf(temp.data + "-->");
			temp = temp.previous;
		}
		System.out.println("null");
	}

	public void insertBegin(int value) {
		ListNode newNode = new ListNode(value);
		if (isEmty()) {
			tail = newNode;
		} else {
			head.previous = newNode;
		}
		newNode.next = head;
		head = newNode;
		length++;
	}

	public void insertLast(int value) {
		ListNode newNode = new ListNode(value);
		if (isEmty()) {
			head = newNode;
		} else {
			tail.next = newNode;
			newNode.previous = tail;
		}
		tail = newNode;
		length++;
	}
	
	public ListNode deleteFirst() {
		if(isEmty()) {
			throw new NoSuchElementException();
		}
		ListNode temp = head;
		if(head == tail) {
			tail = null;
		} else {
			head.next.previous = null;
		}
		head = head.next;
		temp.next = null;
		length--;
		return temp;
	}
	
	public ListNode deleteLast() {
		if(isEmty()) {
			throw new NoSuchElementException();
		}
		ListNode temp = tail;
		if(head == temp) {
			head = null;
		} else {
			tail.previous.next = null;
		}
		tail = tail.previous;
		temp.previous = null;
		length--;
		return temp;
	}

	public static void main(String[] args) {
		DoubleLinkedList dll = new DoubleLinkedList();
		dll.insertLast(3);
		dll.insertLast(2);
		dll.insertLast(7);
		dll.deleteLast();
		dll.displayForward();
	}
}
