package nqt;

public class carrot {

    public static void main(String[] args) {
        String input1 = "mewmewmew";
        int result = alphabeticGapSum(input1);
        System.out.println("Gap Sum: " + result); // Output: 17
    }

    private static int alphabeticGapSum(String input1) {
    int total =0;

    for(int i =0; i < input1.length()-1;i++){

        int current = input1.charAt(i);
        int next = input1.charAt(i+1);

        total += next - current;
    }

        return total;
    }
}
