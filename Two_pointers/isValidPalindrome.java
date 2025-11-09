package Two_pointers;


public class isValidPalindrome {


    public static void main(String[] args) {
        String s  =   "tab a cat";
        String lower = s.toLowerCase();
       
        String trimmed = lower.replaceAll("\\s+","");
        System.out.println(trimmed.trim());
        StringBuilder str = new StringBuilder();
        System.out.println(str);

        for(char c : trimmed.toCharArray()){
        if(Character.isLetterOrDigit(c)){
            str.append(c);
        }
        }
        System.out.println(str);

        System.out.println(ValidPalindrome(str));


    }
    public static boolean ValidPalindrome(StringBuilder s){
        int left=0, right = s.length()-1;
        while(left < right ){
            if(s.charAt(left) !=s.charAt(right)) return false;
            left++;
            right--;
        }

        return true;
    }
}
