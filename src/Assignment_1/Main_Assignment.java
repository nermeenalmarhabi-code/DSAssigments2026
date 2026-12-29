package Assignment_1;
import java.util.Arrays;

public class Main_Assignment {

    public static void main(String[] args) {

        // Arrays
        int[] arr = {10, 20, 30, 40, 50};
        System.out.println("Clone: " + Arrays.toString(ArrayAssignm.cloneArray(arr)));
        System.out.println("Remove 30: " + Arrays.toString(ArrayAssignm.removeSpecificElement(arr, 30)));
        System.out.println("Remove random: " + Arrays.toString(ArrayAssignm.removeRandomElement(arr)));
        ArrayAssignm.reverseArray(arr);
        System.out.println("Reversed: " + Arrays.toString(arr));

        //+++++++++++++++++//+++++++++++++++++++++//++++++++++++++++++++//+++++++++++++++++//
        // Singly Linked List
        SinglyLinkedListAssignm sll1 = new SinglyLinkedListAssignm();
        sll1.addLast(1);
        sll1.addLast(2);
        sll1.addLast(3);
        SinglyLinkedListAssignm sll2 = new SinglyLinkedListAssignm();
        sll2.addLast(4);
        sll2.addLast(5);
        sll1.head = SinglyLinkedListAssignm.concatenate(sll1.head, sll2.head);
        sll1.head = SinglyLinkedListAssignm.rotateRight(sll1.head, 2);
        System.out.println("SLL pos of 4: " + sll1.searchPosition(4));
        System.out.println("SLL index of 4: " + sll1.indexOf(4));
        sll1.removeAtPosition(1);
        sll1.printList();

        //+++++++++++++++++//+++++++++++++++++++//+++++++++++++++++++++//++++++++++++++++++//
        // Circular Linked List
        CircularLinkedListAssignm cll = new CircularLinkedListAssignm();
        cll.insertAtPosition(10, 0);
        cll.insertAtPosition(20, 1);
        cll.insertAtPosition(30, 2);
        cll.insertAtPosition(40, 3);
        System.out.println("CLL index of 30: " + cll.search(30));
        cll.deleteAtPosition(1);
        cll.printList();
        CircularLinkedListAssignm.Node[] halves = cll.splitIntoHalves();
        System.out.println("Split heads: " + (halves[0] != null ? halves[0].data : null) + ", " + (halves[1] != null ? halves[1].data : null));

        //+++++++++++++++++++//++++++++++++++++++++++//+++++++++++++++++++//+++++++++++++++++//
        // Doubly Linked List
        DoublyLinkedListAssignm dll = new DoublyLinkedListAssignm();
        dll.addLast(5);
        dll.addLast(2);
        dll.addLast(5);
        dll.addLast(8);
        dll.removeDuplicates();
        dll.printReverse();
        System.out.println("DLL index of 8: " + dll.search(8));
    }
}
