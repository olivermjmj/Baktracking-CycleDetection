package app.floyd;

public class FloydDemo {

    public static void run() {

        Room a = new Room("A");
        Room b = new Room("B");
        Room c = new Room("C");
        Room d = new Room("D");
        Room e = new Room("E");
        Room f = new Room("F");

        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = c;

        test("Station with cycle", a);

        // Route with an exit
        e.next = f;

        test("Station without cycle", a);

        // Empty route
        test("Empty route", null);

        // Self loop
        Room self = new Room("A");
        self.next = self;

        test("Self loop", self);

        // Same name, different nodes
        Room first = new Room("A");
        Room second = new Room("A");

        first.next = second;

        test("Same name, different nodes", first);

        // Even number of rooms
        test("Even route without cycle", createStation(4, -1));

        // Odd number of rooms
        test("Odd route without cycle", createStation(5, -1));

        benchmark();
    }

    //------------------------------------------------------------------------------------------------------------------

    private static void test(String title, Room head) {

        System.out.println("\n" + title);

        Floyd.Result result = Floyd.detectCycle(head, true);

        printResult(result);
    }

    //------------------------------------------------------------------------------------------------------------------

    private static void printResult(Floyd.Result result) {

        System.out.println("Cycle detected: " + result.hasCycle());

        if (result.hasCycle()) {

            System.out.println("Cycle entry: " + result.entry());
            System.out.println("Cycle length: " + result.cycleLength());
            System.out.println("Tail length: " + result.tailLength());
        }
    }

    //------------------------------------------------------------------------------------------------------------------

    private static Room createStation(int size, int cycleStart) {

        Room head = null;
        Room previous = null;
        Room entry = null;

        for (int i = 0; i < size; i++) {

            Room current = new Room("Room " + i);

            if (head == null) {
                head = current;
            }

            if (previous != null) {
                previous.next = current;
            }

            if (i == cycleStart) {
                entry = current;
            }

            previous = current;
        }

        if (previous != null && entry != null) {
            previous.next = entry;
        }

        return head;
    }

    //------------------------------------------------------------------------------------------------------------------

    private static void benchmark() {

        System.out.println("\nPerformance comparison");

        // JVM warmup
        Room warmup = createStation(10000, 4000);

        for (int i = 0; i < 3; i++) {

            Floyd.detectCycle(warmup, false);
            Floyd.detectWithHashSet(warmup);
        }

        // Create large station outside the measurement
        Room head = createStation(1000000, 400000);

        long start = System.nanoTime();

        Floyd.Result floyd = Floyd.detectCycle(head, false);

        long floydTime = System.nanoTime() - start;

        start = System.nanoTime();

        Floyd.Result hashSet = Floyd.detectWithHashSet(head);

        long hashSetTime = System.nanoTime() - start;

        System.out.println("\nFloyd:");
        printResult(floyd);

        System.out.println("Time: " + floydTime / 1000000.0 + " ms");

        System.out.println("\nHashSet:");
        printResult(hashSet);

        System.out.println("Time: " + hashSetTime / 1000000.0 + " ms");

        System.out.println("\nResults match: " + floyd.equals(hashSet));
    }
}