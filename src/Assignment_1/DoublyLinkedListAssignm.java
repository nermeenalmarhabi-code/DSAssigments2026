package Assignment_1;

import java.util.HashSet;

public class DoublyLinkedListAssignm {

    public static class Node {
        int data;
        Node prev;
        Node next;

        public Node(int data) {
            this.data = data;
        }
    }

    public Node head;
    public Node tail;

    public void addLast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
    }

    //==================//==================//================//===============//==============//
    // Question 10: Remove duplicate elements from doubly linked list
    public void removeDuplicates() {
        HashSet<Integer> seen = new HashSet<>();
        Node curr = head;
        while (curr != null) {
            if (seen.contains(curr.data)) {
                Node nextNode = curr.next;
                if (curr.prev != null) curr.prev.next = curr.next;
                if (curr.next != null) curr.next.prev = curr.prev;
                if (curr == head) head = curr.next;
                if (curr == tail) tail = curr.prev;
                curr = nextNode;
            } else {
                seen.add(curr.data);
                curr = curr.next;
            }
        }
    }

    //===============//===============//==================//================//================//
    // Question 11: Traverse doubly linked list in reverse and print all elements
    public void printReverse() {
        Node curr = tail;
        while (curr != null) {
            System.out.print(curr.data + " <-> ");
            curr = curr.prev;
        }
        System.out.println("null");
    }

    //================//==================//=====================//================//==========//
    // Question 12: Search for an element and return its 0-based index (-1 if not found)
    public int search(int target) {
        Node curr = head;
        int index = 0;
        while (curr != null) {
            if (curr.data == target) return index;
            curr = curr.next;
            index++;
        }
        return -1;
    }
}


