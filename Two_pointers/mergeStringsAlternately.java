package Two_pointers;

public class mergeStringsAlternately {

    public static void main(String[] args) {
        String word1 = "abc";
        String word2 = "pqr";

        System.out.println(mergeAlternately(word1, word2));

    }

    //You are given two strings word1 and word2. Merge the strings by adding letters in alternating order, starting with word1. If a string is longer than the other, append the additional letters onto the end of the merged string.
    // Input: word1 = "abc", word2 = "pqr"
    // Output: "apbqcr"
    // Explanation: The merged string will be merged as so:
    // word1:  a   b   c
    // word2:    p   q   r
    // merged: a p b q c r
    public static String mergeAlternately(String word1, String word2) {

        //intution 1
        //see which string is longer?
        //make new stringbuilder?
        //start with string 1, take first letter, add, then string 2, add, continue, if any string ends, push the rest of the other string?
        StringBuilder str = new StringBuilder();
        for (int i = 0; i < Math.max(word1.length(), word2.length()); i++) {
            if (i < word1.length()) {
                str.append(word1.charAt(i));

            }
            if (i < word2.length()) {
                str.append(word2.charAt(i));

            }
        }
        return str.toString();
    }

}
