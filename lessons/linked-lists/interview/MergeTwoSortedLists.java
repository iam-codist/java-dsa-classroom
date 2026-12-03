import java.util.Arrays;

public class MergeTwoSortedLists {
    public static final class ListNode {
        public final int val;
        public ListNode next;

        public ListNode(int val) {
            this.val = val;
        }
    }

    // Both inputs are sorted and acyclic, and they do not share nodes.
    public static ListNode mergeTwoLists(ListNode left, ListNode right) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        while (left != null && right != null) {
            if (left.val <= right.val) {
                tail.next = left;
                left = left.next;
            } else {
                tail.next = right;
                right = right.next;
            }
            tail = tail.next;
        }

        tail.next = left != null ? left : right;
        return dummy.next;
    }

    private static ListNode list(int... values) {
        ListNode head = null;
        for (int i = values.length - 1; i >= 0; i--) {
            ListNode node = new ListNode(values[i]);
            node.next = head;
            head = node;
        }
        return head;
    }

    private static void check(String name, ListNode node, int... expected) {
        for (int value : expected) {
            if (node == null || node.val != value) {
                throw new AssertionError(name + " expected " + Arrays.toString(expected));
            }
            node = node.next;
        }
        if (node != null) {
            throw new AssertionError(name + " returned extra nodes or a cycle");
        }
        System.out.println("PASS " + name);
    }

    private static void printList(ListNode head) {
        for (ListNode current = head; current != null; current = current.next) {
            System.out.print(current.val + " -> ");
        }
        System.out.println("null");
    }

    private static void runTests() {
        check("interleaved lists", mergeTwoLists(list(1, 3, 5), list(2, 4, 6)),
                1, 2, 3, 4, 5, 6);
        check("empty left list", mergeTwoLists(list(), list(0, 2)), 0, 2);
        check("empty right list", mergeTwoLists(list(1, 2), list()), 1, 2);
        check("two empty lists", mergeTwoLists(list(), list()));
        check("negative and repeated values", mergeTwoLists(list(-2, 1, 1), list(-2, 1, 3)),
                -2, -2, 1, 1, 1, 3);
        check("attach remaining left chain", mergeTwoLists(list(3, 4, 5), list(1, 2)),
                1, 2, 3, 4, 5);
    }

    public static void main(String[] args) {
        if (args.length == 1 && args[0].equals("--test")) {
            runTests();
            return;
        }

        ListNode left = list(1, 3, 5);
        ListNode right = list(2, 4, 6);

        System.out.print("Left list:   ");
        printList(left);
        System.out.print("Right list:  ");
        printList(right);

        ListNode merged = mergeTwoLists(left, right);
        System.out.print("Merged list: ");
        printList(merged);
    }
}
