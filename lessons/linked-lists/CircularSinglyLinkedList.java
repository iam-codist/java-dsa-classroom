import java.util.Scanner;

public class CircularSinglyLinkedList {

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
        if (head == null) {
            head = node;
            tail = node;
            node.next = node;
            return;
        }
        node.next = head;
        head = node;
        tail.next = head;
    }

    // 2. Insert at the end
    public void addLast(int value) {
        if (head == null) {
            addFirst(value);
            return;
        }
        Node node = new Node(value);
        node.next = head;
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
        current.next = node;
        return true;
    }

    // 4. Delete the first node
    public boolean deleteFirst() {
        if (head == null) {
            return false;
        }
        if (head == tail) {
            clear();
            return true;
        }
        head = head.next;
        tail.next = head;
        return true;
    }

    // 5. Delete the last node
    public boolean deleteLast() {
        if (head == null) {
            return false;
        }
        if (head == tail) {
            clear();
            return true;
        }

        Node current = head;
        while (current.next != tail) {
            current = current.next;
        }
        tail = current;
        tail.next = head;
        return true;
    }

    // 6. Delete the first matching value
    public boolean delete(int value) {
        if (head == null) {
            return false;
        }
        Node previous = tail;
        Node current = head;
        do {
            if (current.data == value) {
                if (head == tail) {
                    head = null;
                    tail = null;
                    return true;
                }
                previous.next = current.next;
                if (current == head) {
                    head = current.next;
                }
                if (current == tail) {
                    tail = previous;
                }
                tail.next = head;
                return true;
            }
            previous = current;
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

        Node previous = tail;
        Node current = head;
        do {
            Node next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        } while (current != head);

        tail = head;
        head = previous;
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
    public void print() {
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

    // Main method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CircularSinglyLinkedList list = new CircularSinglyLinkedList();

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

        System.out.println("\nDelete value 30:");
        list.delete(30);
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
