package nqt;

import java.util.Arrays;
import java.util.Scanner;

public class minJumps {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        System.out.println(Arrays.toString(arr));
        System.out.println(func(arr));
    }

    public static int func(int[] arr){

     int n = arr.length;
     if(arr[0]%2 != 0) return -1;
     for(int h = 1; h<n; h++){
         boolean validHop = true;
         int current = 0;

         while(current < n){
             if(arr[current] %2 !=0){
                validHop = false;
                break;
             }
             current = current+h;
             if(current >= n){
                 break;
         }
         }
         if(validHop) return h;

     }


     return -1;
    }
}
