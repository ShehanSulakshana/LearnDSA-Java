public class DoublyLinkedList {

    DoublyNode head;

    public DoublyLinkedList(){
        this.head = null;
    }

//    public boolean isEmpty(){
//        if (head==null){
//            return true;
//        }else{
//            return false;
//        }
//    }


    public void insertAtBeginning(int data){
        DoublyNode newNode = new DoublyNode(data);
        newNode.next = head;

        if (head != null){
            head.prev = newNode;
        }
        head = newNode;
    }


    public void insertAtEnd(int data){
        DoublyNode newNode = new DoublyNode(data);

        if (head==null){
            head = newNode;
            return;
        }
        DoublyNode temp = head;
        while (temp.next != null){
            temp = temp.next;
        }

        temp.next  = newNode;
        newNode.prev = temp;
    }


    public void deleteFromBeginning(){
        if (head==null){
            return;
        }
        DoublyNode temp = head;
        head = head.next;

        if (head!=null){  //check bcz,this new head could be null if there was only one node in the list.
            head.prev = null;
        }
        temp.next = null;
    }


    public void deleteFromEnd(){
        if (head==null){
            return;
        }
        if (head.next==null) {
            head = null;
            return;
        }

        DoublyNode temp = head;
        while(temp.next!=null){
            temp = temp.next;
        }
        temp.prev.next = null;
        temp.prev = null;
    }

    public void forwardTraversal(){
        if (head == null){
            System.out.println("List is empty.");
            return;
        }
        DoublyNode temp = head;
        while(temp!=null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public void backwardTraversal(){
        DoublyNode temp = head;
        while(temp.next!= null){  //go to last node
            temp = temp.next;
        }
        while(temp != null){ // come backwards from that place until meet null for prev
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }
        System.out.println();
    }




}
