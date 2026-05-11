public class ArrayStack {

    int size;
    int top;
    int[] stackArray;


    public ArrayStack(int size){
        this.size = size;
        stackArray = new int[size];
        top = -1;
    }

    public boolean isEmpty(){
        return top==-1;
    }

    public void push(int data){
        if(top== size-1){
            System.out.println("Stack OverFlow");
            return;
        }
        top++;
        stackArray[top] = data;
    }

    public int pop(){
        if (isEmpty()){
            System.out.println("StackUnder Flow");
            return -1;
        }else {
            int data = stackArray[top];
            stackArray[top]= 0;
            top--;
            return data;
        }
    }

    public int top(){
        return stackArray[top];
    }

    public void printStack(){
        if(isEmpty()){
            System.out.println("Stack is empty.");
            return;
        }
        for(int i : stackArray){
            System.out.print(i+ " ");
        }
        System.out.println();
    }




}
