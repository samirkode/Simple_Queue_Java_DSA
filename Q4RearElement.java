public class Q4RearElement {
    static int[] queue = {5, 10, 15, 20, 25};
    static int front = 0;
    static int rear = 4;

    static void getRear() {
        if (front > rear) {
            System.out.println("Queue is Empty");
        } else {
            System.out.println("Rear Element: " + queue[rear]);
        }
    }

    public static void main(String[] args) {
        getRear();
    }
}
