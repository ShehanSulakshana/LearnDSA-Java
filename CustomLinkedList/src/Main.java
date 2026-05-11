public class Main {
    public static void main(String[] args) {

        LinkedList ll = new LinkedList();

        ll.insertAtBeginning(5);
        ll.insertEnd(10);
        ll.insertEnd(20);
        ll.insertEnd(30);
        ll.insertEnd(40);
        ll.printlist();

        ll.insertAtSpecificPosition(100 ,30);
        ll.printlist();


//        ll.deleteFromBeginning();
//        ll.printlist();
//
//        ll.deleteEnd();
//        ll.printlist();
//
//        ll.deleteSpecificPosition(30);
//        ll.printlist();

    }
}