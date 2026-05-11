public class Selection_Sort {

    public static void main(String[] args){

        int[] arr = {6,5,3,8,2,1};
        int n = arr.length;

        printarr(arr);


        for (int i = 0; i < n-1 ; i++) {
            int minIndex = i;

            for (int j=i+1  ; j<n ; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            if (minIndex != i){
                int temp = arr[i];
                arr[i] = arr[minIndex];
                arr[minIndex] = temp;
            }
        }



        printarr(arr);
    }

    private static void printarr(int a[]) {
        System.out.println("\nPrint array :");
        for(int num:a){
            System.out.print(num + " ");
        }
        System.out.println();
    }

}
