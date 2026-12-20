/*
Given an integer array nums, find the subarray with the largest sum, and return its sum.
Example 1:

Input:
int[] nums = new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4};

Output: 6
Explanation: The subarray [4,-1,2,1] has the largest sum 6.

Example 2:
Input:
int[] nums = new int[]{1};

Output: 1
Explanation: The subarray [1] has the largest sum 1.
Example 3:

Input:
int[] nums = new int[]{5, 4, -1, 7, 8};

Output: 23
Explanation: The subarray [5,4,-1,7,8] has the largest sum 23.
*/

import java.util.*;

public class Solution {

  public static int maxSumarray(int [] nums){
    
    // need to use kadane algorithm;

    int currentSum = nums[0];
    int maxSum = nums[0];

    for(int i=1; i<nums.length; i++ ){

      currentSum = Math.max(currentSum + nums[i], nums[i]);
      maxSum = Math.max(maxSum, currentSum);

    }

     return maxSum;
  }

  public static void main(String args[]){

    int [] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
    System.out.println(maxSumarray(nums));

  }
}