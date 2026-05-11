public class Main {
    public static void main(String[] args) {

        DoublyLinkedList dlist = new DoublyLinkedList();

        dlist.insertAtBeginning(10);
        dlist.insertAtBeginning(20);
        dlist.insertAtBeginning(30);
        dlist.insertAtEnd(0);

        dlist.forwardTraversal();
        dlist.backwardTraversal();

        System.out.println();

        dlist.deleteFromBeginning();
        dlist.forwardTraversal();

        dlist.deleteFromEnd();
        dlist.forwardTraversal();

    }
}