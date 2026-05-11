public class ArrayList<T> {
    //<T> generic types / string , integers - ArrayList<String> / ArrayList<Integer>

    Object[] elements;
    int size ;
    static final int DEFAULT_CAPACITY = 5 ;

    public ArrayList(){
        elements = new Object[DEFAULT_CAPACITY];
        this.size = 0;
    }

    //Insertion
    public void add(T element){
        if (size == elements.length){
            resize();
        }
        elements[size] = element;
        size++;
    }

    private void resize(){
        // new t[] -> not allowed
        T[] newElements = (T[]) new Object[elements.length*2]; //object type array

        for (int i = 0; i < size ; i++) {
            newElements[i] = (T) elements[i]; //generic type array
        }
        elements = newElements;
    }

    public T get(int index){
        if (index<0 || index>=size){
            throw new IndexOutOfBoundsException("Index out of bound");
        }
        return (T) elements[index];
    }


    public void set(int index, T element){
        if (index<0 || index>=size){
            throw new IndexOutOfBoundsException("Index out of bound");
        }
        elements[index] = element;
    }

    public T remove(int index){
        if (index<0 || index>size){
            throw new IndexOutOfBoundsException("Index out of bound");
        }
        T removedElement = (T) elements[index];

        for (int i=index ; i<size-1 ; i++ ){
            elements[i] = elements[i+1];
        }
        elements[size-1] = null;
        size--;
        return removedElement;
    }


}
