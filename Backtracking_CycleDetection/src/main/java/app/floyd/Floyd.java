package app.floyd;

import java.util.HashSet;
import java.util.Set;

public class Floyd {

    public record Result(Room entry, int cycleLength, int tailLength) {

        public boolean hasCycle() {
            return entry != null;
        }
    }

    //------------------------------------------------------------------------------------------------------------------

    public static Result detectCycle(Room head, boolean trace) {

        Room slow = head;
        Room fast = head;

        int iteration = 0;

        if (trace) {System.out.printf("%-12s %-12s %-12s%n", "Iteration", "Slow", "Fast");

            printStep("Start", slow, fast);
        }

        // Phase 1: Detect cycle
        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;

            iteration++;

            if (trace) {
                printStep(String.valueOf(iteration), slow, fast);
            }

            if (slow == fast) {

                Room meeting = slow;

                if (trace) {
                    System.out.println("Meeting point: " + meeting);
                }

                // Phase 2: Find cycle entry
                slow = head;

                int tailLength = 0;

                if (trace) {
                    System.out.println("\nFinding cycle entry:");
                    printStep("Start", slow, fast);
                }

                while (slow != fast) {

                    slow = slow.next;
                    fast = fast.next;

                    tailLength++;

                    if (trace) {

                        printStep(String.valueOf(tailLength), slow, fast);
                    }
                }

                Room entry = slow;

                // Phase 3: Find cycle length
                int cycleLength = countCycle(meeting, trace);

                return new Result(entry, cycleLength, tailLength);
            }
        }

        return new Result(null, 0, -1);
    }

    //------------------------------------------------------------------------------------------------------------------

    private static int countCycle(Room meeting, boolean trace) {

        int length = 1;

        Room current = meeting.next;

        if (trace) {
            System.out.println("\nCounting cycle length:");
            System.out.println(meeting + " -> " + current);
        }

        while (current != meeting) {

            Room previous = current;

            current = current.next;
            length++;

            if (trace) {
                System.out.println(previous + " -> " + current);
            }
        }

        return length;
    }

    //------------------------------------------------------------------------------------------------------------------

    public static Result detectWithHashSet(Room head) {

        Set<Room> visited = new HashSet<>();

        Room current = head;

        while (current != null) {

            if (!visited.add(current)) {

                int cycleLength = countCycle(current, false);

                int tailLength = visited.size() - cycleLength;

                return new Result(current, cycleLength, tailLength);
            }

            current = current.next;
        }

        return new Result(null, 0, -1);
    }

    //------------------------------------------------------------------------------------------------------------------

    private static void printStep(String iteration, Room slow, Room fast) {

        System.out.printf("%-12s %-12s %-12s%n", iteration, slow, fast);
    }
}