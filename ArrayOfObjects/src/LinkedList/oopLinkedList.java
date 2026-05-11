package LinkedList;

public class oopLinkedList {

    public static void main(String[] args){
        LinkedList linkedlist = new LinkedList(); //LinkedList object

        linkedlist.insertEnd(5);
        linkedlist.insertEnd(10);
        linkedlist.insertEnd(15);
        linkedlist.insertEnd(20);
        linkedlist.insertEnd(25);
        linkedlist.show();

        linkedlist.insertStart(1);
        linkedlist.show();

        linkedlist.insertSpecificPosition(15,555);
        linkedlist.show();

        linkedlist.deleteSpecificPosition(15);
        linkedlist.show();

        linkedlist.deleteStart();
        linkedlist.show();

        linkedlist.deleteEnd();
        linkedlist.show();


    }
}
