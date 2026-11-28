public class Question4 {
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

    static void getRear() {
        if (front > rear) {
            System.out.println("Queue Underflow");
        } else {
            System.out.println("Rear Element: " + queue[rear]);
        }
    }

    public static void main(String[] args) {
        enqueue(5);
        enqueue(10);
        enqueue(15);
        enqueue(20);
        enqueue(25);

        getRear();
    }
}