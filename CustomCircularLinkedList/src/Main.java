public class Main {
    public static void main(String[] args) {

        CircularLinkedList cList = new CircularLinkedList();

        cList.insertAtBeginning(10);
        cList.insertAtEnd(20);
        cList.insertAtEnd(30);
        cList.insertAtEnd(40);
        cList.insertAtEnd(50);
        cList.print();

        cList.deleteFromBeginning();
        cList.print();

        cList.deleteFromEnd();
        cList.print();





    }
}