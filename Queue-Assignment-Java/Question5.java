public class Question5 {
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

    static void dequeue() {
        if (front > rear) {
            System.out.println("Queue Underflow");
        } else {
            System.out.println("Deleted Element: " + queue[front]);
            front++;
        }
    }

    static void display() {
        if (front > rear) {
            System.out.println("Queue Underflow");
        } else {
            System.out.print("Queue: ");
            for (int i = front; i <= rear; i++) {
                System.out.print(queue[i] + " ");
            }
            System.out.println();
        }
    }

    static void getFront() {
        if (front > rear) {
            System.out.println("Queue Underflow");
        } else {
            System.out.println("Front: " + queue[front]);
        }
    }

    static void getRear() {
        if (front > rear) {
            System.out.println("Queue Underflow");
        } else {
            System.out.println("Rear: " + queue[rear]);
        }
    }

    public static void main(String[] args) {
        enqueue(10);
        enqueue(20);
        enqueue(30);

        dequeue();

        enqueue(40);
        enqueue(50);

        display();
        getFront();
        getRear();
    }
}
