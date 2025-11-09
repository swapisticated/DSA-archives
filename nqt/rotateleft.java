package nqt;

import java.util.*;

public class rotateleft {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int d = scanner.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        int[] result = rotLeft(arr, d);

        for (int j : result) {
            System.out.print(j + " ");

        }


        scanner.close();
    }
     static int[] rotLeft(int[] arr, int d){

        rotate(arr,0,d-1);
        rotate(arr,d,arr.length-1);
        rotate(arr,0,arr.length-1);

        return arr;
     }

     static void rotate(int[] arr, int start, int end){

        while(start <end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
     }

}

