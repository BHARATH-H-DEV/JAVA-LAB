import java.util.*;

class Node {
    int val;
    Node next;
    Node prev;

    Node(int val) {
        this.val = val;
    }
}

class doublylinkedlist {
    public static void main(String[] args) {
        int n = 5;
        Node head = null;
        Node tail = null;

        for (int i = 0; i < n; i++) {
            Node newNode = new Node(i * 10);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        Node curr = head;
        while (curr != null) {
            System.out.print(curr.val);
            if (curr.next != null) System.out.print(" <-> ");
            curr = curr.next;
        }
        System.out.println();

        curr = tail;
        while (curr != null) {
            System.out.print(curr.val);
            if (curr.prev != null) System.out.print(" <-> ");
            curr = curr.prev;
        }
        System.out.println();
    }
}
