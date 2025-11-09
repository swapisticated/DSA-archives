package nqt;

import java.util.Scanner;

public class zigzac {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input the dimensions of the matrix
        int m = scanner.nextInt();
        int n = scanner.nextInt();

        // Call the uniquePaths function to calculate the result
        int result = uniquePaths(m, n);

        // Print the result
        System.out.println(result);

        // Close the scanner
        scanner.close();
    }

    public static int uniquePaths(int m, int n) {
        // Your code logic here


        return 0;
    }
}
