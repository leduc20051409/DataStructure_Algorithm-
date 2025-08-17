package Data_structures.LinkedList;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class SingleLinkedList {
    static Scanner sc = new Scanner(System.in);
    private ListNode head;

    private class ListNode {
        private int data;
        private ListNode next;

        public ListNode(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public int length() {
        if (head == null) {
            return 0;
        }
        int count = 0;
        ListNode current = head;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    public void display() {
        ListNode current = head;
        while (current != null) {
            System.out.print(current.data + "-->");
            current = current.next;
        }
        System.out.println("null");
    }

    public void insertFirst(int value) {
        ListNode new_Node = new ListNode(value);
        new_Node.next = head;
        head = new_Node;
    }

    public void insertLast(int value) {
        ListNode new_Node = new ListNode(value);
        if (head == null) {
            head = new_Node;
            return;
        }
        ListNode current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = new_Node;
    }

    public void insert(int position, int value) {
        ListNode node = new ListNode(value);
        if (position == 1) {
            node.next = head;
            head = node;
        } else {
            ListNode previous = head;
            int count = 1;
            while (count < position - 1) {
                previous = previous.next;
                count++;
            }
            ListNode current = previous.next;
            previous.next = node;
            node.next = current;
        }
    }

    public ListNode deleteFirst() {
        if (head == null) {
            return null;
        }
        ListNode temp = head;
        head = head.next;
        temp.next = null;
        return temp;
    }

    public ListNode deleteLast() {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode current = head;
        ListNode previous = null;
        while (current.next != null) {
            previous = current;
            current = current.next;
        }
        previous.next = null;
        return current;
    }

    public void deletePosition(int position) {
        if (position == 1) {
            head = head.next;
        } else {
            ListNode previous = head;
            int count = 1;
            while (count < position - 1) {
                previous = previous.next;
                count++;
            }
            ListNode current = previous.next;
            previous.next = current.next;
        }
    }

    public void deleteByKey(int key) {
        ListNode current = head;
        ListNode temp = null;
        if (current != null && current.data == key) {
            head = current.next;
            return;
        }
        while (current != null && current.data != key) {
            temp = current;
            current = current.next;
        }
        if (current == null) return;
        temp.next = current.next;
    }

    public boolean findElement(int key) {
        if (head == null) {
            return false;
        }
        ListNode current = head;
        while (current != null) {
            if (current.data == key) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public ListNode reverse(ListNode head) {
        if (head == null) {
            return head;
        }
        ListNode current = head;
        ListNode previous = null;
        ListNode next = null;
        while (current != null) {
            next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }
        return previous;
    }

    public ListNode findMiddle() {
        if (head == null) {
            return head;
        }
        ListNode slowPtr = head;
        ListNode fastPtr = head;
        while (fastPtr != null && fastPtr.next != null) {
            slowPtr = slowPtr.next;
            fastPtr = fastPtr.next.next;
        }
        return slowPtr;
    }

    public ListNode findNode(int position) {
        if (head == null) {
            return head;
        }
        if (position < 0 || position > length()) {
            throw new IllegalArgumentException("Invalid index");
        }
        ListNode current = head;
        int count = 1;
        while (count < position) {
            current = current.next;
            count++;
        }
        return current;
    }

    public ListNode findFromEnd(int n) {
        if (head == null) {
            return head;
        }
        if (n <= 0) {
            throw new IllegalArgumentException("Invalid index");
        }
        ListNode mainPtr = head;
        ListNode refPtr = head;
        int count = 0;
        while (count < n) {
            if (refPtr == null) {
                throw new IllegalArgumentException(n + " is greater than number of nodes");
            }
            refPtr = refPtr.next;
            count++;
        }
        while (refPtr != null) {
            refPtr = refPtr.next;
            mainPtr = mainPtr.next;
        }
        return mainPtr;
    }

    public void removeDuplicate() {
        if (head == null) {
            return;
        }
        ListNode current = head;
        while (current != null && current.next != null) {
            if (current.data == current.next.data) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }
    }

    public boolean containLoop(ListNode head) {
        ListNode fast = head;
        ListNode slow = head;
        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
            if (fast == slow) {
                return true;
            }
        }
        return false;
    }

    public ListNode removeElements(ListNode head, int val) {
        if (head == null) {
            return null;
        }
        head.next = removeElements(head.next, val);
        return (head.data == val) ? head.next : head;
    }

    public boolean isPalindrome(ListNode head) {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ListNode current = head;
        while (current != null) {
            arrayList.add(current.data);
            current = current.next;
        }
        if (arrayList.size() == 1) {
            return true;
        }
        System.out.println(Arrays.toString(arrayList.toArray()));
        int left = 0;
        int right = arrayList.size() - 1;
        while (left < right) {
            if (arrayList.get(left) != arrayList.get(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    /**
     * Leetcode (2)
     * @param l1 is first linked list
     * @param l2 is the second linked list
     * @return another linked list is included every number in sum of l1 and l2 after reversed
     */
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummyHead = new ListNode(0);
        ListNode current = dummyHead;
        int carry = 0;
        while (l1 != null || l2 != null || carry != 0) {
            int digit1 = (l1 != null) ? l1.data : 0;
            int digit2 = (l2 != null) ? l2.data : 0;

            int sum = digit1 + digit2 + carry;
            int digit = sum % 10;
            carry = sum / 10;

            ListNode newNode = new ListNode(digit);
            current.next = newNode;
            current = current.next;

            l1 = (l1 != null) ? l1.next : null;
            l2 = (l2 != null) ? l2.next : null;
        }
        ListNode result = dummyHead.next;
        dummyHead.next = null;
        return result;
    }

    public static void main(String[] args) {
        SingleLinkedList sll1 = new SingleLinkedList();
        sll1.insertFirst(2);
        sll1.insertFirst(4);
        sll1.insertFirst(3);
        //sll1.insertFirst(0);
        SingleLinkedList sll2 = new SingleLinkedList();
        sll2.insertFirst(5);
        sll2.insertFirst(6);
        sll2.insertFirst(4);
        //sll2.insertFirst(0);
        SingleLinkedList sll = new SingleLinkedList();
        sll.head = sll.addTwoNumbers(sll1.head, sll2.head);
        sll.display();
    }
}
