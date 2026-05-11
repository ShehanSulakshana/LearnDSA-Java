public class Insertion_Sort {

    private static void printarr(int a[]) {
        System.out.println("\nPrint array :");
        for(int num:a){
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public static void main(String[] args){

        int[] arr = {2,9,5,1,7};
        int key;

        printarr(arr);

        for (int i = 1 ; i < arr.length ; i++) {

            key = arr[i];
            int j = i-1;

            while ( j>=0 && arr[j]>key ){

                arr[j+1] = arr[j]; // shift to next position j -> j+1
                j--;

            }
            arr[j+1] = key;

        }

        printarr(arr);

    }



}
