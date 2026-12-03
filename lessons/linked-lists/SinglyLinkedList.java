import java.util.Scanner;

public class SinglyLinkedList {

    private static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    private Node head;
    private Node tail;

    // 1. Insert at the beginning
    public void addFirst(int value) {
        Node node = new Node(value);

        node.next = head;
        head = node;

        if (tail == null) {
            tail = node;
        }
    }

    // 2. Insert at the end
    public void addLast(int value) {
        Node node = new Node(value);

        if (head == null) {
            head = node;
            tail = node;
            return;
        }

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

        Node node = new Node(value);

        node.next = current.next;
        current.next = node;

        if (node.next == null) {
            tail = node;
        }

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
        }

        return true;
    }

    // 5. Delete the last node
    public boolean deleteLast() {

        if (head == null) {
            return false;
        }

        if (head == tail) {
            head = null;
            tail = null;
            return true;
        }

        Node current = head;

        while (current.next != tail) {
            current = current.next;
        }

        current.next = null;
        tail = current;

        return true;
    }

    // 6. Delete by value using TWO POINTERS
    public boolean delete(int value) {

        if (head == null) {
            return false;
        }

        if (head.data == value) {
            head = head.next;

            if (head == null) {
                tail = null;
            }

            return true;
        }

        Node previous = head;
        Node current = head.next;

        while (current != null) {

            if (current.data == value) {

                previous.next = current.next;

                if (current == tail) {
                    tail = previous;
                }

                return true;
            }

            previous = current;
            current = current.next;
        }

        return false;
    }

    // 7. Delete by value using a SINGLE POINTER
    public boolean deleteSinglePointer(int value) {

        if (head == null) {
            return false;
        }

        if (head.data == value) {
            head = head.next;

            if (head == null) {
                tail = null;
            }

            return true;
        }

        Node current = head;

        while (current.next != null) {

            if (current.next.data == value) {

                current.next = current.next.next;

                if (current.next == null) {
                    tail = current;
                }

                return true;
            }

            current = current.next;
        }

        return false;
    }

    // 8. Search for a value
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

    // 9. Count the number of nodes
    public int size() {

        int count = 0;
        Node current = head;

        while (current != null) {
            count++;
            current = current.next;
        }

        return count;
    }

    // 10. Reverse the linked list
    public void reverse() {

        Node previous = null;
        Node current = head;

        tail = head;

        while (current != null) {

            Node next = current.next;

            current.next = previous;

            previous = current;
            current = next;
        }

        head = previous;
    }

    // 11. Check whether the list is empty
    public boolean isEmpty() {
        return head == null;
    }

    // 12. Clear the linked list
    public void clear() {
        head = null;
        tail = null;
    }

    // 13. Print the linked list
    public void print() {

        Node current = head;

        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }

        System.out.println("null");
    }

    // Main method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SinglyLinkedList list = new SinglyLinkedList();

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

        System.out.println("\nOriginal linked list:");
        list.print();

        System.out.println("\nInsert at beginning:");
        list.addFirst(5);
        list.print();

        System.out.println("\nInsert at end:");
        list.addLast(100);
        list.print();

        System.out.println("\nInsert 15 at index 2:");
        list.addAtIndex(2, 15);
        list.print();

        System.out.println("\nDelete first node:");
        list.deleteFirst();
        list.print();

        System.out.println("\nDelete last node:");
        list.deleteLast();
        list.print();

        System.out.println("\nDelete 30 using two pointers:");
        list.delete(30);
        list.print();

        System.out.println("\nDelete 20 using single pointer:");
        list.deleteSinglePointer(20);
        list.print();

        System.out.println("\nContains 40: " + list.contains(40));

        System.out.println("Size: " + list.size());

        System.out.println("\nReverse linked list:");
        list.reverse();
        list.print();

        System.out.println("\nIs empty: " + list.isEmpty());

        System.out.println("\nClear linked list:");
        list.clear();
        list.print();

        sc.close();
    }
}
