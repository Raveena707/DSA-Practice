package _04_Stack;

class Stack {
    int arr[];
    int top;

    Stack(int size) {
        arr = new int[size];
        top = -1;
    }

    boolean isEmpty() {
        if (top == -1) {
            return true;
        }
        return false;
    }

    boolean isFull() {
        return top == arr.length - 1;
    }

    void push(int data) {
        if (isFull()) {
            System.out.println("Stack is Full!");
            return;
        }
        arr[++top] = data;
    }

    int pop() {
        if (isEmpty()) {
            System.out.println("can't pop from empty stack!");
            return -1;
        }
        int temp = arr[top];
        arr[top--] = Integer.MAX_VALUE; // +ve infinity
        return temp;
    }

    int peek() {
        if (!isEmpty()) {
            return arr[top];
        }
        throw new RuntimeException("stack is empty!");
    }

}

public class ArrayStack {
    public static void main(String[] args) {
        // Stack -> LIFO
        // Box -> C -> C++ -> Java -> Python

        Stack box = new Stack(5);
        // box.peek();
        // box.pop();
        box.push(10);
        box.push(20);
        box.push(30);
        box.push(40);
        box.push(50);
        // box.push(60);
        box.pop();
        box.pop();

        // System.out.println(box.peek());

        System.out.println("Elements are:");
        while (!box.isEmpty()) {
            int num=box.pop();
            System.out.println(num);
        }
    }
}
