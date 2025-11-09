package Two_pointers;

public class validPalindrome2 {

    //check if palindrome after deleting atmost 1 char from the string
    public static void main(String[] args) {
        String s = "abca";
        System.out.println(isPalindrome(s));
        // intution 1 - remove 1 char and check if palindrom 
        //need to check by removing all chars one by one and if at any combination if palindrome return true
        //if after complete itreation no palindrome return false
        //n^2 solution but ok
        // for(int i =0; i< s.length(); i++){
        //     StringBuilder temp = new StringBuilder(s);
        //     temp.deleteCharAt(i);
        //     // System.out.println(isPalindrome(temp));
        //     if(isPalindrome(temp)){
        //         System.out.println(true);
        //         return;
        //     }
        // }   
        // System.out.println(false);     
        //optimal apporach - two pointers
        //left =0, right = length -1;
        //if left and right match move inward
        //if mismatch, move in both directions and check ispalindrome, 
        //this works because we only have to remove 1 char, so either removing left or right
        //return true if any of two returns true, i.e there is a palindrome after removing one of the left or right
        //return false if both dont 
        //ok lets go broski!!!!
    }

    private static boolean isPalindrome(String s) {
        int left = 0, right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return isPalindromeOptimal(s, left + 1, right) || isPalindromeOptimal(s, left, right - 1);
            }
            left++;
            right--;
        }
        return true;
    }

    private static boolean isPalindromeOptimal(String s, int l, int r) {
        while (l < r) {
            if (s.charAt(l) != s.charAt(r)) {
                return false;
            }
            l++;
            r--;
        }

        return true;
    }

    // private static boolean isPalindrome(StringBuilder s) {
    //        int left=0, right = s.length()-1;
    //     while(left < right ){
    //         if(s.charAt(left) !=s.charAt(right)) return false;
    //         left++;
    //         right--;
    //     }
    //     return true;
    // }
}
