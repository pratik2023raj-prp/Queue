import java.util.Scanner;

public class Question1 {
    static int[] queue;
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

    static void display() {
        if (front > rear) {
            System.out.println("Queue Underflow");
        } else {
            System.out.print("Queue: ");
            for (int i = front; i <= rear; i++) {
                System.out.print(queue[i] + " ");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        queue = new int[n];

        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            enqueue(x);
        }

        display();
        sc.close();
    }
}