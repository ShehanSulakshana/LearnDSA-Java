public class Main {
    public static void main(String[] args) {

        ArrayStack arrayStack = new ArrayStack(5);

        arrayStack.push(10);
        arrayStack.push(20);
        arrayStack.push(30);
        arrayStack.push(40);
        arrayStack.push(50);
        arrayStack.push(60);

        arrayStack.printStack();


        System.out.println(arrayStack.pop());
        System.out.println(arrayStack.pop());
        arrayStack.printStack();
        System.out.println(arrayStack.top());


    }
}