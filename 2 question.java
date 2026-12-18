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

        // 1. Build the initial doubly linked list from N values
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

        // Read X (insert at beginning) and Y (insert at end)
        int x = sc.nextInt();
        int y = sc.nextInt();

        // 2. Insert X at the beginning
        Node newHead = new Node(x);
        if (head == null) {
            head = newHead;
            tail = newHead;
        } else {
            newHead.next = head;
            head.prev = newHead;
            head = newHead;
        }

        // 3. Insert Y at the end
        Node newTail = new Node(y);
        if (tail == null) {
            head = newTail;
            tail = newTail;
        } else {
            newTail.prev = tail;
            tail.next = newTail;
            tail = newTail;
        }

        // 4. Print from head to tail
        Node curr = head;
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
