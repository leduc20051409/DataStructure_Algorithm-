package Data_structures.stack;

import java.util.Stack;

public class StackArray<T> {
    private int maxsize;
    private T[] stack;
    private int top;

    @SuppressWarnings ("unchecked")
    public StackArray(int maxsize) {
        this.maxsize = maxsize;
        this.stack = (T[]) new Object[maxsize];
        this.top = -1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public int size() {
        return top + 1;
    }

    public void push(T element) {
        if (top == maxsize - 1) {
            System.out.println("Stack is full");
        }
        stack[++top] = element;
    }

    public T pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return null;
        }
        return stack[top--];
    }

    public T peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return null;
        }
        return stack[top];
    }

    public static void main(String[] args) {
        StackArray<Integer> stackArray = new StackArray<>(12);
        stackArray.push(1);
        stackArray.push(2);
        stackArray.push(3);
        System.out.println(stackArray.peek());
        System.out.println(stackArray.size());
    }
}

