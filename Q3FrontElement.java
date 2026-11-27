public class Q3FrontElement {
    static int[] queue = {15, 25, 35, 45, 55};
    static int front = 0;
    static int rear = 4;

    static void peek() {
        if (front > rear) {
            System.out.println("Queue is Empty");
        } else {
            System.out.println("Front Element: " + queue[front]);
        }
    }

    public static void main(String[] args) {
        peek();
    }
}
