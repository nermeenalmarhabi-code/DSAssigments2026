package Assignment_1;

public class CircularLinkedListAssignm {

    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
        }
    }

    public Node tail;

    //==================//====================//===================//====================//
    // Question 13: Insert a node at a specific 0-based position
    public void insertAtPosition(int data, int position) {
        Node newNode = new Node(data);
        if (tail == null) {
            tail = newNode;
            tail.next = tail;
            return;
        }
        if (position <= 0) {
            newNode.next = tail.next;
            tail.next = newNode;
            return;
        }
        Node curr = tail.next;
        for (int i = 0; i < position - 1 && curr != tail; i++) {
            curr = curr.next;
        }
        newNode.next = curr.next;
        curr.next = newNode;
        if (curr == tail) {
            tail = newNode;
        }
    }
    //===================//====================//==================//==================//
    // Question 14: Delete a node from a specific 0-based position
    public void deleteAtPosition(int position) {
        if (tail == null || position < 0) return;

        Node head = tail.next;
        if (head == tail && position == 0) {
            tail = null;
            return;
        }

        if (position == 0) {
            tail.next = head.next;
            return;
        }

        Node prev = head;
        for (int i = 0; i < position - 1 && prev.next != head; i++) {
            prev = prev.next;
        }
        Node target = prev.next;
        if (target == head) return;

        prev.next = target.next;
        if (target == tail) {
            tail = prev;
        }
    }

    // Question 15: Search for an element and return 0-based index (-1 if not found)
    public int search(int target) {
        if (tail == null) return -1;
        Node curr = tail.next;
        int index = 0;
        do {
            if (curr.data == target) return index;
            curr = curr.next;
            index++;
        } while (curr != tail.next);
        return -1;
    }

    // Question 16: Split circular linked list into two halves (returns [head1, head2])
    public Node[] splitIntoHalves() {
        if (tail == null) return new Node[]{null, null};
        Node head = tail.next;
        if (head == tail) return new Node[]{head, null};

        Node slow = head;
        Node fast = head;
        while (fast.next != head && fast.next.next != head) {
            slow = slow.next;
            fast = fast.next.next;
        }
        if (fast.next.next == head) {
            fast = fast.next;
        }

        Node head1 = head;
        Node head2 = slow.next;

        slow.next = head1;
        fast.next = head2;

        return new Node[]{head1, head2};
    }

    public void printList() {
        if (tail == null) {
            System.out.println("Empty");
            return;
        }
        Node curr = tail.next;
        do {
            System.out.print(curr.data + " -> ");
            curr = curr.next;
        } while (curr != tail.next);
        System.out.println("(back to head)");
    }
}
