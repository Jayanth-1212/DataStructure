package Linked_list;

class SNode {
    int data;
    SNode next;

    public SNode(int data) {
        this.data = data;
    }
}

public class Stack_Code {
    static SNode top = null;

    public static void push(int data) {
        SNode node = new SNode(data);
        node.next = top;
        top = node;
        System.out.println(data + " pushed to stack");
    }

    public static void pop() {
        if (top == null) {
            System.out.println("Stack is empty");
            return;
        }
        System.out.println(top.data + " popped from stack");
        top = top.next;
    }

    public static void peek() {
        if (top == null) {
            System.out.println("Stack is empty");
        } else {
            System.out.println("Top element is: " + top.data);
        }
    }
    public static boolean isEmpty() {
        return top == null;
    }

    public static void main(String[] args) {
        push(10);
        push(20);
        push(30);
    }
}
