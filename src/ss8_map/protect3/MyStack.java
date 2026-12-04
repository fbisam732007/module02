package ss8_map.protect3;

public class MyStack<T> {
    private Object[] data;
    private int top;
    private int capacity;

    public MyStack(int capacity) {
        this.capacity = capacity;
        this.data = new Object[capacity];
        this.top = -1;
    }

    public boolean isEmpty() { return top == -1; }
    public boolean isFull() { return top == capacity - 1; }

    public void push(T value) {
        if (isFull()) throw new RuntimeException("Stack đầy!");
        data[++top] = value;
    }

    @SuppressWarnings("unchecked")
    public T pop() {
        if (isEmpty()) throw new RuntimeException("Stack rỗng!");
        return (T) data[top--];
    }

    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) throw new RuntimeException("Stack rỗng!");
        return (T) data[top];
    }

    public int size() { return top + 1; }
}
