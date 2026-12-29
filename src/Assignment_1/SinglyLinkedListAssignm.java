package Assignment_1;

public class SinglyLinkedListAssignm {
    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
        }
    }

    public Node head;

    public void addLast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node curr = head;
        while (curr.next != null) curr = curr.next;
        curr.next = newNode;
    }

    //=================//===============//===============//===============//=================//
    // Question 5: Concatenate two linked lists
    public static Node concatenate(Node head1, Node head2) {
        if (head1 == null) return head2;
        if (head2 == null) return head1;
        Node curr = head1;
        while (curr.next != null) curr = curr.next;
        curr.next = head2;
        return head1;
    }

    //=================//================//=================//===================//================//
    // Question 6: Rotate a linked list to the right by k places
    public static Node rotateRight(Node head, int k) {
        if (head == null || head.next == null || k <= 0) return head;

        int length = 1;
        Node tail = head;
        while (tail.next != null) {
            tail = tail.next;
            length++;
        }

        k = k % length;
        if (k == 0) return head;

        //===> Make circular temporarily ()
        tail.next = head;
        int stepsToNewTail = length - k;
        Node newTail = head;
        for (int i = 1; i < stepsToNewTail; i++) {
            newTail = newTail.next;
        }
        Node newHead = newTail.next;
        newTail.next = null;
        return newHead;
    }

    //===================//=====================//=======================//==================//
    // Question 7: Search for element and return its 1-based position (-1 if not found)
    public int searchPosition(int target) {
        Node curr = head;
        int pos = 1;
        while (curr != null) {
            if (curr.data == target) return pos;
            curr = curr.next;
            pos++;
        }
        return -1;
    }

    //====================//===================//======================//==================//
    // Question 8: Find 0-based index of a given data value (-1 if not found)
    public int indexOf(int target) {
        Node curr = head;
        int index = 0;
        while (curr != null) {
            if (curr.data == target) return index;
            curr = curr.next;
            index++;
        }
        return -1;
    }

    //=================//==================//================//================//=============//
    // Question 9: Remove node at specific 0-based position
    public void removeAtPosition(int position) {
        if (head == null || position < 0) return;
        if (position == 0) {
            head = head.next;
            return;
        }
        Node curr = head;
        for (int i = 0; i < position - 1 && curr.next != null; i++) {
            curr = curr.next;
        }
        if (curr.next != null) {
            curr.next = curr.next.next;
        }
    }

    public void printList() {
        Node curr = head;
        while (curr != null) {
            System.out.print(curr.data + " -> ");
            curr = curr.next;
        }
        System.out.println("null");
    }
}