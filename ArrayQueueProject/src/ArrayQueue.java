public class ArrayQueue {

    int[] queue; //Array to store queue elements
    int front;  //points to the first element
    int rear;  //points to the last element
    int capacity; //Maximum size of the queue
    int count;  //Current size of the queue


    public ArrayQueue(int capacity){

        queue = new int[capacity];
        this.capacity = capacity;
        this.front = 0;
        this.rear= -1;
        this.count = 0;
    }

    public boolean isEmpty(){
        if (count==0){
            return true;
        }
        return false;
    }

    public boolean isFull(){
        if (capacity==count){
            return true;
        }
        return false;
    }

    public int peek(){
        if (isEmpty()){
            System.out.println("Queue is empty.");
            return -1;
        }else {
            return queue[front];
        }
    }


    public void enqueue(int element){
        if (isFull()){
            System.out.println("Queue Overflow");
        }else{
            rear++;
            queue[rear] = element;
            count++;
        }
    }


    public void dequeue(){
        if (isEmpty()){
            System.out.println("Queue Underflow");
        }else {
            front++;
            count--;
        }
    }

    public void printQueue(){
        if (isEmpty()){
            System.out.println("Queue is empty");
        }else {
            for(int i:queue){
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }










}
