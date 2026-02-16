public class QueueDriver {
    public static void main(String[] args) {
        Queue<String> q = new Queue<>();

        System.out.println("=== Queue driver ===");
        System.out.println("isEmpty: " + q.isEmpty());
        System.out.println("size: " + q.size());

        q.enqueue("A");
        q.enqueue("B");
        q.enqueue("C");
        System.out.println("After enqueue A,B,C -> size: " + q.size());
        System.out.print("Iterate: ");
        for (String s : q) System.out.print(s + " ");
        System.out.println();

        System.out.println("dequeue: " + q.dequeue());
        System.out.println("dequeue: " + q.dequeue());
        System.out.println("After 2 dequeues -> size: " + q.size());
        System.out.print("Iterate: ");
        for (String s : q) System.out.print(s + " ");
        System.out.println();

        for (int i = 1; i <= 10; i++) q.enqueue("X" + i);
        System.out.println("After enqueue X1..X10 -> size: " + q.size());

        System.out.print("Drain: ");
        while (!q.isEmpty()) System.out.print(q.dequeue() + " ");
        System.out.println();

        System.out.println("isEmpty: " + q.isEmpty());
        System.out.println("size: " + q.size());
    }
}
