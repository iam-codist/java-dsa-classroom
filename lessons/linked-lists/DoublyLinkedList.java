import java.util.Scanner;

public class DoublyLinkedList {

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
            return;
        }

        node.next = head;
        head.prev = node;
        head = node;
    }

    // 2. Insert at the end
    public void addLast(int value) {
        Node node = new Node(value);

        if (head == null) {
            head = node;
            tail = node;
            return;
        }

        node.prev = tail;
        tail.next = node;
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

        Node current = head;

        for (int i = 0; i < index - 1 && current != null; i++) {
            current = current.next;
        }

        if (current == null) {
            return false;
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

        head = head.next;

        if (head == null) {
            tail = null;
        } else {
            head.prev = null;
        }

        return true;
    }

    // 5. Delete the last node
    public boolean deleteLast() {

        if (tail == null) {
            return false;
        }

        tail = tail.prev;

        if (tail == null) {
            head = null;
        } else {
            tail.next = null;
        }

        return true;
    }

    // 6. Delete the first matching value
    public boolean delete(int value) {

        if (head == null) {
            return false;
        }

        if (head.data == value) {
            head = head.next;

            if (head == null) {
                tail = null;
            } else {
                head.prev = null;
            }

            return true;
        }

        Node current = head.next;

        while (current != null) {

            if (current.data == value) {

                current.prev.next = current.next;

                if (current == tail) {
                    tail = current.prev;
                } else {
                    current.next.prev = current.prev;
                }

                return true;
            }

            current = current.next;
        }

        return false;
    }

    // 7. Search for a value
    public boolean contains(int value) {

        Node current = head;

        while (current != null) {

            if (current.data == value) {
                return true;
            }

            current = current.next;
        }

        return false;
    }

    // 8. Count the number of nodes
    public int size() {

        int count = 0;
        Node current = head;

        while (current != null) {
            count++;
            current = current.next;
        }

        return count;
    }

    // 9. Reverse the linked list
    public void reverse() {

        Node current = head;

        while (current != null) {

            Node next = current.next;

            current.next = current.prev;
            current.prev = next;

            current = next;
        }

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

        Node current = head;

        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }

        System.out.println("null");
    }

    // 13. Backward traversal
    public void printBackward() {

        Node current = tail;

        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.prev;
        }

        System.out.println("null");
    }

    // Main method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        DoublyLinkedList list = new DoublyLinkedList();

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
