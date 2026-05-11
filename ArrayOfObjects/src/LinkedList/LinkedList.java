package LinkedList;

public class LinkedList {

    Node head; //Head node (First node) -- null

    public void insertEnd(int data){

        Node node = new Node();
        node.data = data;

        if(head==null) { //check whether linkedListlist is empty (That means we are adding first element).
            this.head = node; //set head reference to the added node
        } else{          //if there are elements we have to find the end node which has null as reference.
            Node n = head; //temporary node ,which used to go through nodes
            while(n.next != null){ //Iterating through List
                n = n.next; //Help to jump next node , update n node by accessing next node using next value in current node.
            }
            n.next = node; // update that null next value with the reference to the new node we are adding.

        }
    }


    public void insertStart(int data){
        Node node = new Node();
        node.data = data;

        node.next = this.head; // if elements available head value will assign ,if not it will be null.
        this.head = node; // as we are adding first node ,we should let head to refer our current first node.
    }


    public void insertSpecificPosition(int position , int data){
        Node node = new Node();
        node.data = data;

        if (this.head==null){
            return;
        }else if (this.head.next == null) {
            this.head = null;
        }else{
            Node n = head;
            while(n.next!= null){
                if(n.data == position){ // If we found the value.
                    node.next= n.next; //setting next value of new node ,with the help of the next value of the node before it.
                    n.next = node; //updating next value of node before= the new node to the new node.
                }
                n = n.next;
            }
        }
    }



    public void deleteSpecificPosition(int postion){
        if(this.head == null) {
            return;
        } else {
            Node n = head;
            Node prev = head; // to store previous node before the position ,where we gonna delete
            while (n.next!= null){
                if (n.data == postion){
                    prev.next = n.next; //updating previous node reference as the position's next value.
                    //n.next = null;
                }
                prev = n; // store current node in prev . so it will be sit one node backward than the node.
                n = n.next;
            }
        }
    }

    public void deleteStart(){
        head = head.next; // head is now refers to 2nd element ,instead of 1st element.
    }

    public void deleteEnd(){
        Node node = new Node();

        Node n = head;
        Node prev = head;
        while (n.next!=null){
            prev = n;
            n = n.next;
        }
        prev.next = null; //Updating reference of node before the last node as null. so last node won't get reached.
    }




    public void show(){
        Node n = head;
        while (n.next != null){
            System.out.print(n.data + " ");
            n = n.next;
        }
        System.out.print(n.data);
        System.out.println();
    }



}
