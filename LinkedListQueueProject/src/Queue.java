public class Queue {

    QueueNode top,front,rear;

    public Queue(){
        front = null;
        rear = null;
    }

    public void enqueue(int data){
        QueueNode newNode = new QueueNode(data);

        if (rear==null){
            front = newNode;
            rear = newNode;
        }else{
            rear.next = newNode;
            rear=newNode;
        }
    }

    public void dequeue(){
        if (rear==null){
            System.out.println("Queue Underflow");
        }else{
            front = front.next;
            if (front==null){
                rear = null;
            }
        }
    }

    public void print(){
        if (front==null){
            System.out.println("Queue is empty");
        }else {
            QueueNode temp = front;
            while (temp != null){
                System.out.print(temp.data +" ");
                temp = temp.next;
            }
            System.out.println();
        }
    }




}
