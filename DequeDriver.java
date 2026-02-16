public class DequeDriver {
    public static void main(String[] args) {
        Deque<Integer> d = new Deque<>();

        System.out.println("=== Deque driver ===");
        System.out.println("isEmpty: " + d.isEmpty());
        System.out.println("size: " + d.size());

        d.pushLeft(2);
        d.pushLeft(1);
        d.pushRight(3);
        d.pushRight(4);
        System.out.println("After pushLeft 2,1 and pushRight 3,4 -> size: " + d.size());

        System.out.print("Iterate: ");
        for (int x : d) System.out.print(x + " ");
        System.out.println();

        System.out.println("popLeft: " + d.popLeft());
        System.out.println("popRight: " + d.popRight());
        System.out.println("After popLeft + popRight -> size: " + d.size());

        System.out.print("Iterate: ");
        for (int x : d) System.out.print(x + " ");
        System.out.println();

        d.pushLeft(10);
        d.pushRight(20);
        d.pushLeft(5);
        System.out.println("After pushLeft 10,5 and pushRight 20 -> size: " + d.size());
        System.out.print("Drain left: ");
        while (!d.isEmpty()) System.out.print(d.popLeft() + " ");
        System.out.println();

        System.out.println("isEmpty: " + d.isEmpty());
        System.out.println("size: " + d.size());
    }
}
