public class Bubble_Sort {

    public static void main(String[] args){

        int[] nums = {8,6,9,2,4,5};
        int size = nums.length;
        int temp;
        int count = 0;

        System.out.println("Before sorting");
        for(int num: nums){
            System.out.print(num + " ");
        }


        for (int i = 0; i < size ; i++) {
            for (int j = 0; j < size-1 ; j++) {

                if (nums[j]>nums[j+1]){
                    temp = nums[j];
                    nums[j] = nums[j+1];
                    nums[j+1] = temp;
                }
            }

        }


        System.out.println("\nAfter sorting");
        for(int num: nums){
            System.out.print(num + " ");
        }
        System.out.println(count);


    }

}
