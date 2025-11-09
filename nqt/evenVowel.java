package nqt;

import java.util.Arrays;
import java.util.Scanner;

public class evenVowel {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String S = sc.nextLine();

        System.out.println(func(S));
    }

    public static String func(String S) {

        String[] words = S.split(" ");
        String res = "00";
        int maxLen = 0;

        for (String word : words) {

            int len = word.length();
            char first = Character.toLowerCase(word.charAt(0));
            if ((len % 2 == 0) && isVowel(first)){
                maxLen = Math.max(maxLen,len);
                res =  word;
            }

         }
        return res;
    }
    static boolean isVowel(char ch) {
        return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u';
    }

}
