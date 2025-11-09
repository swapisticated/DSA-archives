package prefixSum;

import java.util.Arrays;

public class leftmostMiddleIndex {

    public static int findMiddleIndex(int[] nums) {

        int[] prefArr = new int[nums.length];
        prefArr[0] = nums[0];
        for(int i =1; i <nums.length; i++){
            prefArr[i] +=   prefArr[i-1] + nums[i];
        }
//        System.out.println(Arrays.toString(prefArr));

        for(int i = 0; i < nums.length;i++){
            int leftSum = (i == 0) ? 0 : prefArr[i - 1];
            int rightSum = prefArr[nums.length-1] - leftSum - nums[i];

            if(leftSum == rightSum) return i;
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] nums = {2,3,-1,8,4};
        System.out.println(        findMiddleIndex(nums));
    }
}
