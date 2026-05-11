public class Quick_Sort {


    private static void printarr(int a[]) {

        System.out.println("\nPrint array :");
        for(int num:a){
            System.out.print(num + " ");
        }
        System.out.println();

    }


    private static void quicksort(int[] arr, int low, int high) {

        if (low >= high){
            return;
        }

        int pivot = arr[high];
        int i = -1;

        for (int j=low; j<high ; j++){
            if (arr[j]<pivot){
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i+1];
        arr[i+1] = arr[high];
        arr[high] = temp;

        int pivotIndex = i+1;

        quicksort(arr , low , pivotIndex-1); // left partition
        quicksort(arr, pivotIndex+1 , high); // right partition

    }


    public static void main(String[] args){


        int[] arr = {1,5,4,9,7,8};

        printarr(arr);

        quicksort(arr , 0 , arr.length-1);

        printarr(arr);


    }


}
