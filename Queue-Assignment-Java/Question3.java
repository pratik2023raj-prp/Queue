public class Question3 {
    static int[] queue = new int[5];
    static int front = 0;
    static int rear = -1;

    static void enqueue(int x) {
        if (rear == queue.length - 1) {
            System.out.println("Queue Overflow");
        } else {
            rear++;
            queue[rear] = x;
        }
    }

    static void getFront() {
        if (front > rear) {
            System.out.println("Queue Underflow");
        } else {
            System.out.println("Front Element: " + queue[front]);
        }
    }

    public static void main(String[] args) {
        enqueue(15);
        enqueue(25);
        enqueue(35);
        enqueue(45);
        enqueue(55);

        getFront();
    }
}