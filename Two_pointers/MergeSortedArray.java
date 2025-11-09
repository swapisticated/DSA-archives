package Two_pointers;
// You are given two integer arrays nums1 and nums2, sorted in non-decreasing order, and two integers m and n, representing the number of elements in nums1 and nums2 respectively.

// Merge nums1 and nums2 into a single array sorted in non-decreasing order.
// The final sorted array should not be returned by the function, but instead be stored inside the array nums1. To accommodate this, nums1 has a length of m + n, where the first m elements denote the elements that should be merged, and the last n elements are set to 0 and should be ignored. nums2 has a length of n.
// Example 1:
// Input: nums1 = [1,2,3,0,0,0], m = 3, nums2 = [2,5,6], n = 3
// Output: [1,2,2,3,5,6]
// Explanation: The arrays we are merging are [1,2,3] and [2,5,6].
// The result of the merge is [1,2,2,3,5,6] with the underlined elements coming from nums1.
public class MergeSortedArray {

    public static void main(String[] args) {

        int[] nums1 = {1, 2, 3, 0, 0, 0};
        int[] nums2 = {2, 5, 6};

        int m = 3;
        int n = 3;

        merge(nums1, nums2, m, n); // ← THIS WAS MISSING
        System.out.println(java.util.Arrays.toString(nums1));
    }
    //intution 1 - brute force
    //simply iterate on the nums1 and nums2, add all elements to new array...
    //sort them
    //update nums1 with new array? 

    //what we know ?
    //we have to merge the both arrays
    //increasing order 
    //dont create a new array, modify nums1
    //nums1 length = m + n, where m are the number of elements in nums1, and rest are 0s for extra space req after merging
    //nums2 length = n
    //what we think ????
    //both arrays might have some same numbers, neeed to put them si0e by side!
    //we will keep two pointers 1 in nums1, 2nd in nums2, 
    //if nums1[i] > nums[j] swap
    //if nums1[i] > nums[j] noswap
    //if nums1[i] == nums[j] no swap ??
    //wait we cant swap simply, we need to swap in
    //whatever we thought was bs
    //new thinking (ai assisted hehe)
    //input arrays are acending order bitch thats the leverage
    //we start from the end of nums1 (m -1) and nums2 (n -1)?
    //pointers there, for both arrays?
    //then we compare if the  last elements of both arrays, whichever is bigger goes to the end of nums1?
    //do this in reverse for loop ? 
    //if same element, just push?
    // int l = nums1[m+n-1]
    //STEPS 
    //outer loop until nums2 has elements,
    //reverse for loop over final array legth nums1 
    //compare nums1[l] and nums[r]
    public static void merge(int[] nums1, int[] nums2, int m, int n) {
        int i = m - 1;
        int j = n - 1;
        int k = m + n - 1; //final nums1 length
        while (j >= 0) {
            if (i >= 0 && nums1[i] > nums2[j]) {
                nums1[k] = nums1[i];
                i--;
            } else {
                nums1[k] = nums2[j];
                j--;
            }
            k--;
        }

    }

}
