import java.util.EmptyStackException;

public class ArrayStack<T> {
    private static final int DEFAULT_CAPACITY = 2;
    private T[] stack;
    private int top;


    public ArrayStack() {
        this(DEFAULT_CAPACITY);
    }


    public ArrayStack(int initialCapacity) {
        stack = (T[]) new Object[initialCapacity];
        top = 0;
    }


    public void push(T element) {
        if (top == stack.length) {
            expandCapacity();
        }
        stack[top++] = element;
    }

    public T pop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        T item = stack[--top];
        stack[top] = null;
        return item;
    }


    public T peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return stack[top - 1];
    }


    public boolean isEmpty() {
        return top == 0;
    }

    public int size() {
        return top;
    }

    private void expandCapacity() {
        int newCapacity = stack.length * 2;
        T[] newStack = (T[]) new Object[newCapacity];
        if (top >= 0) System.arraycopy(stack, 0, newStack, 0, top);
        stack = newStack;
    }


    public void display() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        System.out.println("Elements in the stack:");
        for (int i = 0; i < top; i++) {
            System.out.println(stack[i]);
        }
    }

    public static void main(String[] args) {
        ArrayStack<Integer> stack = new ArrayStack<>();

        System.out.println("Pushing elements...");
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.display();

        System.out.println("\nTop element: " + stack.peek());
        System.out.println("Stack size: " + stack.size());

        System.out.println("\nPopping one element: " + stack.pop());
        stack.display();

        System.out.println("\nIs stack empty? " + stack.isEmpty());
    }
}
