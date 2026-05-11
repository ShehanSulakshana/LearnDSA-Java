
public class LinkedList {

    Node head;

    public LinkedList(){
        this.head = null;
    }

    // Checking whether thw list is already empty
    public boolean isEmpty(){
        if (this.head == null){
            return true;
        }else{
            return false;
        }
    }

    //-- Insertion
    //Insert at the front
    public void insertAtBeginning(int data){
        Node newNode = new Node(data);
        if (isEmpty()){
            this.head = newNode;
        }else{
            newNode.next = this.head;
            this.head = newNode;
        }
    }

    //insert at end
    public void insertEnd(int data){
        Node newNode = new Node(data);
        if (isEmpty()){
            this.head = newNode;
        }else{
            Node temp = head;
            while(temp.next != null){
                temp = temp.next;
            }
            temp.next = newNode;
        }
    }


    //insert at specific position
    public void insertAtSpecificPosition(int data , int checkedValue){
        Node newNode = new Node(data);
        if (isEmpty()){
            this.head = newNode;
        }else {
            Node temp = this.head;
            while (temp != null){
                if (temp.data ==  checkedValue){
                    newNode.next = temp.next;
                    temp.next = newNode;
                }
                temp = temp.next;
            }
        }
    }


    //list elements
    public void printlist(){
        if (isEmpty()){
            System.out.println("Linked list is empty");
        }else {
            Node temp = this.head;
            while(temp!=null){
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            System.out.println();
        }
    }


    //-- delete

    //delete form beginning
    public void deleteFromBeginning(){
        if (isEmpty()){
            return;
        } else if (this.head.next == null) {
            this.head = null;
        }else{
            this.head = this.head.next;
        }
    }

    //delete from end
    public void deleteEnd(){
        if(isEmpty()){
            return;
        }else if (this.head.next == null){
            this.head = null;
        }else{
            Node temp = this.head;
            while (temp.next.next != null){
                temp = temp.next;
            }
            temp.next = null;
        }
    }

    // delete from specific position
    public void deleteSpecificPosition(int position){
        if (isEmpty()){
            return;
        }else if (this.head.next == null) {
            this.head = null;
        }else{
            Node temp = this.head;
            Node prev = this.head;
            while (temp != null){
                if (temp.data == position){
                    prev.next = temp.next;
                    temp.next = null;
                }
                prev = temp;
                temp = temp.next;
            }
        }
    }










}
