import java.util.Scanner;

class Node {
    int val;
    Node next;
    Node prev;

    Node(int val) {
        this.val = val;
    }
}

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

        // 1. Build the doubly linked list from N values
        for (int i = 0; i < n; i++) {
            int val = sc.nextInt();
            Node newNode = new Node(val);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        // Read X (value to insert) and P (0-based index to insert after)
        int x = sc.nextInt();
        int p = sc.nextInt();

        // 2. Move to the node at index P
        Node curr = head;
        for (int i = 0; i < p && curr != null; i++) {
            curr = curr.next;
        }

        // 3. Insert new node with value X just after curr
        if (curr != null) {
            Node newNode = new Node(x);
            Node nextNode = curr.next;

            newNode.next = nextNode;
            newNode.prev = curr;
            curr.next = newNode;

            if (nextNode != null) {
                nextNode.prev = newNode;
            } else {
                // Inserted after the old tail, so update tail
                tail = newNode;
            }
        }

        // 4. Print from head to tail
        curr = head;
        while (curr != null) {
            System.out.print(curr.val);
            if (curr.next != null) {
                System.out.print(" ");
            }
            curr = curr.next;
        }
        System.out.println();

        // 5. Print from tail to head
        curr = tail;
        while (curr != null) {
            System.out.print(curr.val);
            if (curr.prev != null) {
                System.out.print(" ");
            }
            curr = curr.prev;
        }
        System.out.println();

        sc.close();
    }
}
