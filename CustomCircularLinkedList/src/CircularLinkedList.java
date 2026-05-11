public class CircularLinkedList {

    CircularNode head;

    public CircularLinkedList(){
        this.head = null;
    }

    public void insertAtBeginning(int data){
        CircularNode newNode = new CircularNode(data);

        if (this.head==null) {
            this.head = newNode;
            newNode.next = head;  // to make it circular ,connect it back to head
        }else{
            CircularNode temp = this.head;

            while (temp.next != this.head){
                temp = temp.next;
            }

            temp.next = newNode;
            newNode.next = head;
        }
    }


    public void insertAtEnd(int data){
        CircularNode newNode = new CircularNode(data);

        if(this.head==null){
            this.head = newNode;
            newNode.next = head;  // to make it circular ,connect it back to head
        }else{
            CircularNode temp = head;
            while (temp.next != this.head){
                temp = temp.next;
            }

            temp.next = newNode;
            newNode.next = head;
        }
    }


    public void deleteFromBeginning(){
        if (this.head==null){
            System.out.println("list is empty");
            return;
        }else if(this.head.next == null){
            this.head = null;
        }else{
            CircularNode temp = head;

            while (temp.next != this.head){
                temp = temp.next;
            }

            this.head = head.next;
            temp.next = this.head;
        }
    }

    public void deleteFromEnd(){
        if (this.head == null){
            System.out.println("list is empty");
            return;
        }else if(this.head.next == null){
            this.head = null;
        }else{
            CircularNode temp = head;
            while (temp.next.next != this.head){
                temp = temp.next;
            }
            temp.next = head;
        }
    }

    public void print(){
        CircularNode temp = this.head;
        while(temp.next!=head){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }


}

