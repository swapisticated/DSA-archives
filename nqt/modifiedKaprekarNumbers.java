package nqt;

import java.util.Iterator;
import java.util.Scanner;

public class modifiedKaprekarNumbers {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int p = sc.nextInt();
        int q = sc.nextInt();
        boolean found = false;
        for(int i = p; i<=q;i++ ){
        if(kaprekar(i)){
            System.out.print(i + " ");
            found = true;
            }
        }
        if(!found){
            System.out.println("NOT VALID");
        }
        sc.close();


    }

    public static boolean kaprekar(int n){
        long square = (long) n *n;
        int d = String.valueOf(n).length();
        String str = String.valueOf(square);

        String right = str.length() >= d ? str.substring(str.length()-d) : str;
        String left = str.length() > d ? str.substring(0,str.length()-d): "0";

        int l = Integer.parseInt(left);
        int r = Integer.parseInt(right);

        return (l + r )== n;
    }
}
