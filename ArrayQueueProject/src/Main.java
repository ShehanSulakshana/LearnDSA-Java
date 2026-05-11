//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ArrayQueue arrayQueue = new ArrayQueue(5);

        arrayQueue.enqueue(5);
        arrayQueue.enqueue(10);
        arrayQueue.enqueue(15);
        arrayQueue.enqueue(20);
        arrayQueue.enqueue(25);
        arrayQueue.enqueue(30);

        arrayQueue.printQueue();
        System.out.println("Peek -> " + arrayQueue.peek());

        arrayQueue.dequeue();
        arrayQueue.printQueue();
        System.out.println("Peek -> " + arrayQueue.peek());




    }
}