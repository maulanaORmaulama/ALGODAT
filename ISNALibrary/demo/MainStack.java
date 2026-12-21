package demo;

import stack.EmptyStackException;
import stack.IsnaStack;

public class MainStack {

    public static void main(String[] args) {
        IsnaStack<String> stack = new IsnaStack<>();
        stack.push("A");
        stack.push("B");
        stack.push("C");
        System.out.println("Stack      : " + stack);
        System.out.println("Peek       : " + stack.peek());
        System.out.println("Pop        : " + stack.pop());
        System.out.println("Setelahnya : " + stack + ", size=" + stack.size());

        try {
            new IsnaStack<Integer>().pop();
        } catch (EmptyStackException e) {
            System.out.println("Error (diharapkan): " + e.getMessage());
        }
    }
}