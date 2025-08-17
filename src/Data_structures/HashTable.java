package Data_structures;

public class HashTable {
	private HashNode[] buckets;
	private int numOfBucket;
	private int size;

	public HashTable() {
		this(10);
	}

	public HashTable(int capacity) {
		this.numOfBucket = capacity;
		this.buckets = new HashNode[capacity];
		this.size = 0;
	}

	private class HashNode {
		private Integer key;
		private String value;
		private HashNode next;

		public HashNode(Integer key, String value) {
			this.key = key;
			this.value = value;
			this.next = null;
		}
	}

	public int size() {
		return size;
	}

	public boolean isEmpty() {
		return numOfBucket == 0;
	}

	private int getBucketIndex(Integer key) {
		return key % numOfBucket;
	}

	public void put(Integer key, String value) {
		if (key == null || value == null) {
			throw new IllegalArgumentException("Key or value is invalid");
		}
		int bucketIndex = getBucketIndex(key);
		HashNode head = buckets[bucketIndex];

		while (head != null) {
			if (head.key.equals(key)) {
				head.value = value;
				return;
			}
			head = head.next;
		}
		size++;
		head = buckets[bucketIndex];
		HashNode node = new HashNode(key, value);
		node.next = head;
		buckets[bucketIndex] = node;

	}

	public String get(Integer key) {
		if (key == null) {
			throw new IllegalArgumentException("Key is invalid");
		}
		int bucketIndex = getBucketIndex(key);
		HashNode head = buckets[bucketIndex];

		while (head != null) {
			if (head.key.equals(key)) {
				return head.value;
			}
			head = head.next;
		}
		return null;
	}
	public String remove(Integer key) {
		if (key == null) {
			throw new IllegalArgumentException("Key is invalid");
		}
		int bucketIndex = getBucketIndex(key);
		HashNode head = buckets[bucketIndex];
		HashNode previous = null;
		
		while(head != null) {
			if(head.key.equals(key)) {
				break;
			}
			previous = head;
			head = head.next;
		}
		if(head == null) {
			return null;
		}
		size--;
		if(previous != null) {
			previous.next = head.next;
		} else {
			buckets[bucketIndex] = head.next;
		}
		return head.value;
	}

	public static void main(String[] args) {
		HashTable table = new HashTable(10);
		table.put(3, "duc");
		table.put(5, "nam");
		table.put(9, "quang");
		System.out.println(table.size());
		System.out.println(table.get(5));
		System.out.println(table.remove(3));
		System.out.println(table.size());
	}
}
