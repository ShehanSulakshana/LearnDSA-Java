// Shehan Sulakshana
// 424699817


public class Main {
    public static void main(String[] args) {

        ArrayList<Integer> intList = new ArrayList<>();

        intList.add(10);
        intList.add(20);
        intList.add(30);
        intList.add(40);
        intList.add(50);

        System.out.println();

        intList.add(60);
        intList.add(70);
        intList.add(80);

        // get all elements
        for (int i=0; i<intList.size ; i++){
            System.out.print(intList.get(i) + " ");
        }
        System.out.println();

        // update elements
        intList.set(3,100);
        for (int i=0; i<intList.size ; i++){
            System.out.print(intList.get(i) + " ");
        }

        //remove elements
        System.out.println();
        intList.remove(4);
        for (int i=0; i<intList.size ; i++){
            System.out.print(intList.get(i) + " ");
        }

    }
}