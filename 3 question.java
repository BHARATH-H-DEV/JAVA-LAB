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

        int x = sc.nextInt();
        int p = sc.nextInt();

        Node curr = head;
        for (int i = 0; i < p && curr != null; i++) {
            curr = curr.next;
        }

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

        curr = head;
        while (curr != null) {
            System.out.print(curr.val);
            if (curr.next != null) {
                System.out.print(" ");
            }
            curr = curr.next;
        }
        System.out.println();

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
