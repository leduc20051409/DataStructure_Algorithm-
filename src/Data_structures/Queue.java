package Data_structures;

import java.util.NoSuchElementException;

public class Queue {
	private ListNode front;
	private ListNode rear;
	private int length;

	private class ListNode {
		private int data;
		private ListNode next;

		public ListNode(int data) {
			this.data = data;
			this.next = null;
		}
	}

	public Queue() {
		this.front = null;
		this.rear = null;
		this.length = 0;
	}

	public int length() {
		return length;
	}

	public boolean isEmty() {
		return length == 0;
	}

	public void enQueue(int value) {
		ListNode temp = new ListNode(value);
		if (isEmty()) {
			front = temp;
		} else {
			rear.next = temp;
		}
		rear = temp;
		length++;
	}

	public int deQueue() {
		if (isEmty()) {
			throw new NoSuchElementException("Queue is emty");
		}
		int result = front.data;
		front = front.next;
		if(front == null) {
			rear = null;
		}
		length--;
		return result;
	}

	public int peekRear() {
		if (isEmty()) {
			throw new NoSuchElementException("Queue is emty");
		}
		return rear.data;
	}

	public int peekFront() {
		if (isEmty()) {
			throw new NoSuchElementException("Queue is emty");
		}
		return front.data;
	}

	public void display() {
		if (isEmty()) {
			return;
		}
		ListNode current = front;
		while (current != null) {
			System.out.print(current.data + "-->");
			current = current.next;
		}
		System.out.println("null");
	}

	public static void main(String[] args) {
		Queue queue = new Queue();
		queue.enQueue(1);
		queue.enQueue(2);
		queue.enQueue(3);

		queue.display();
		queue.deQueue();
		queue.display();
		System.out.println(queue.peekRear());

	}
}
