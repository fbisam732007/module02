package ss8_map.protect3;

public class MyQueue<T> {
    private Object[] data;
    private int front;
    private int rear;
    private int size;
    private int capacity;

    public MyQueue(int capacity) {
        this.capacity = capacity;
        this.data = new Object[capacity];
        this.front = 0;
        this.rear = -1;
        this.size = 0;
    }

    public boolean isEmpty() { return size == 0; }
    public boolean isFull() { return size == capacity; }

    public void enqueue(T value) {
        if (isFull()) throw new RuntimeException("Queue đầy!");
        rear = (rear + 1) % capacity;
        data[rear] = value;
        size++;
    }

    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (isEmpty()) throw new RuntimeException("Queue rỗng!");
        T val = (T) data[front];
        front = (front + 1) % capacity;
        size--;
        return val;
    }

    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) throw new RuntimeException("Queue rỗng!");
        return (T) data[front];
    }

    public int size() { return size; }
}
