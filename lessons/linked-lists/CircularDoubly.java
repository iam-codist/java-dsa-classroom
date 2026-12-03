import java.util.Scanner;

public class CircularDoubly {

    private static class Node {
        int data;
        Node next;
        Node prev;

        Node(int data) {
            this.data = data;
        }
    }

    private Node head;
    private Node tail;

    // 1. Insert at the beginning
    public void addFirst(int value) {
        Node node = new Node(value);

        if (head == null) {
            head = node;
            tail = node;

            node.next = node;
            node.prev = node;
            return;
        }

        node.next = head;
        node.prev = tail;

        head.prev = node;
        tail.next = node;

        head = node;
    }

    // 2. Insert at the end
    public void addLast(int value) {
        Node node = new Node(value);

        if (head == null) {
            head = node;
            tail = node;

            node.next = node;
            node.prev = node;
            return;
        }

        node.prev = tail;
        node.next = head;

        tail.next = node;
        head.prev = node;

        tail = node;
    }

    // 3. Insert at a specific index (zero-based)
    public boolean addAtIndex(int index, int value) {

        if (index < 0) {
            return false;
        }

        if (index == 0) {
            addFirst(value);
            return true;
        }

        if (head == null) {
            return false;
        }

        Node current = head;

        for (int i = 0; i < index - 1; i++) {

            current = current.next;

            if (current == head) {
                return false;
            }
        }

        if (current == tail) {
            addLast(value);
            return true;
        }

        Node node = new Node(value);

        node.next = current.next;
        node.prev = current;

        current.next.prev = node;
        current.next = node;

        return true;
    }

    // 4. Delete the first node
    public boolean deleteFirst() {

        if (head == null) {
            return false;
        }

        if (head == tail) {
            head = null;
            tail = null;
            return true;
        }

        head = head.next;

        head.prev = tail;
        tail.next = head;

        return true;
    }

    // 5. Delete the last node
    public boolean deleteLast() {

        if (tail == null) {
            return false;
        }

        if (head == tail) {
            head = null;
            tail = null;
            return true;
        }

        tail = tail.prev;

        tail.next = head;
        head.prev = tail;

        return true;
    }

    // 6. Delete the first matching value
    public boolean delete(int value) {

        if (head == null) {
            return false;
        }

        Node current = head;

        do {
            if (current.data == value) {

                // Only one node exists
                if (head == tail) {
                    head = null;
                    tail = null;
                    return true;
                }

                // Update both connections
                current.prev.next = current.next;
                current.next.prev = current.prev;

                // Update head if necessary
                if (current == head) {
                    head = current.next;
                }

                // Update tail if necessary
                if (current == tail) {
                    tail = current.prev;
                }

                return true;
            }

            current = current.next;

        } while (current != head);

        return false;
    }

    // 7. Search for a value
    public boolean contains(int value) {

        if (head == null) {
            return false;
        }

        Node current = head;

        do {
            if (current.data == value) {
                return true;
            }

            current = current.next;

        } while (current != head);

        return false;
    }

    // 8. Count the number of nodes
    public int size() {

        if (head == null) {
            return 0;
        }

        int count = 0;
        Node current = head;

        do {
            count++;
            current = current.next;

        } while (current != head);

        return count;
    }

    // 9. Reverse the linked list
    public void reverse() {

        if (head == null) {
            return;
        }

        Node current = head;

        do {
            Node next = current.next;

            current.next = current.prev;
            current.prev = next;

            current = next;

        } while (current != head);

        // Swap head and tail
        Node temp = head;
        head = tail;
        tail = temp;
    }

    // 10. Check whether the list is empty
    public boolean isEmpty() {
        return head == null;
    }

    // 11. Clear the linked list
    public void clear() {
        head = null;
        tail = null;
    }

    // 12. Forward traversal
    public void printForward() {

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node current = head;

        do {
            System.out.print(current.data + " -> ");
            current = current.next;

        } while (current != head);

        System.out.println("HEAD");
    }

    // 13. Backward traversal
    public void printBackward() {

        if (tail == null) {
            System.out.println("List is empty");
            return;
        }

        Node current = tail;

        do {
            System.out.print(current.data + " -> ");
            current = current.prev;

        } while (current != tail);

        System.out.println("TAIL");
    }

    // Main method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CircularDoubly list = new CircularDoubly();

        System.out.print("How many nodes do you want? ");
        int count = sc.nextInt();

        if (count < 0) {
            System.out.println("Node count cannot be negative");
            sc.close();
            return;
        }

        for (int i = 0; i < count; i++) {

            System.out.print("Enter value " + (i + 1) + ": ");
            int value = sc.nextInt();

            list.addLast(value);
        }

        System.out.println("\nForward Traversal:");
        list.printForward();

        System.out.println("\nBackward Traversal:");
        list.printBackward();

        System.out.println("\nInsert at beginning:");
        list.addFirst(5);
        list.printForward();

        System.out.println("\nInsert at end:");
        list.addLast(100);
        list.printForward();

        System.out.println("\nInsert 15 at index 2:");
        list.addAtIndex(2, 15);
        list.printForward();

        System.out.println("\nDelete first node:");
        list.deleteFirst();
        list.printForward();

        System.out.println("\nDelete last node:");
        list.deleteLast();
        list.printForward();

        System.out.println("\nDelete value 30:");
        list.delete(30);
        list.printForward();

        System.out.println("\nContains 40: " + list.contains(40));

        System.out.println("Size: " + list.size());

        System.out.println("\nReverse linked list:");
        list.reverse();
        list.printForward();

        System.out.println("\nBackward Traversal:");
        list.printBackward();

        System.out.println("\nIs empty: " + list.isEmpty());

        System.out.println("\nClear linked list:");
        list.clear();
        list.printForward();

        sc.close();
    }
}
