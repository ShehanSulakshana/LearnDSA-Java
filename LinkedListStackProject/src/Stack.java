public class Stack {
    StackNode top;

    public Stack(){
        this.top = null;
    }

    public boolean isEmpty(){
        if (top == null){
            return true;
        }
        return false;
    }

    public void push(int data){
        StackNode newNode = new StackNode(data);
        if(isEmpty()) {
            this.top = newNode;
        }else{
            newNode.next = top;
            top = newNode;
        }
    }

    public int pop(){
        if(isEmpty()){
            System.out.println("Stack is empty");
            return -1;
        }
        int deleted = top.data;
        top = top.next;
        return deleted;
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
        }
        return top.data;
    }

    public void print(){
        if (isEmpty()){
            System.out.println("Stack is empty");
            return;
        }
        StackNode temp = top;
        while (temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

}
