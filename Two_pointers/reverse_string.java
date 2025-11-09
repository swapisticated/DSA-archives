package Two_pointers;

import java.util.Arrays;

public class reverse_string {

    //reverse in place

    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6};

        int left = 0;
        int right = arr.length-1;
        while(left < right){
            swap(arr,left, right);
            left++;
            right--;
        }
        System.out.println(Arrays.toString(arr));

    }

    private static void swap(int[] arr, int left, int right) {
        int temp;
        temp = arr[left];
        arr[left] =arr[right];
        arr[right] = temp;

    }

    //initialise two pointer
    //left =0
    //right = length -1?

    //while left < right
    //swap arr[left] with arr[right]
//left++ and right--
}
