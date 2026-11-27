public class Q2Dequeue {
    static int[] queue = {10, 20, 30, 40, 50};
    static int front = 0;
    static int rear = 4;

    static void dequeue() {
        if (front > rear) {
            System.out.println("Queue Underflow");
        } else {
            System.out.println("Deleted Element: " + queue[front]);
            front++;
        }
    }

    static void display() {
        System.out.print("Queue: ");
        for (int i = front; i <= rear; i++) {
            System.out.print(queue[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        dequeue();
        display();
    }
}
