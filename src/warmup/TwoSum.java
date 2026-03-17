package warmup;/*
Given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.

You may assume that each input would have exactly one solution, and you may not use the same element twice.

You can return the answer in any order.



Example 1:

Input: nums = [2,7,11,15], target = 9
Output: [0,1]
Explanation: Because nums[0] + nums[1] == 9, we return [0, 1].
Example 2:

Input: nums = [3,2,4], target = 6
Output: [1,2]
Example 3:

Input: nums = [3,3], target = 6
Output: [0,1]


Constraints:

2 <= nums.length <= 104
-109 <= nums[i] <= 109
-109 <= target <= 109
Only one valid answer exists.

Follow-up: Can you come up with an algorithm that is less than O(n2) time complexity?

 */

import java.util.*;

public class TwoSum {

    /*
        O(n^2) time
        O(1) space
     */
    public static int[] twoSumBrute(int[] nums, int target) {
        for(int first=0; first<nums.length; first++) {
            for(int second=first+1; second<nums.length; second++) {
                if(nums[first] + nums[second]==target) {
                    return new int[]{first,second};
                }
            }
        }
        return new int[]{0,0};
    }

    /*
        O(n) time
        O(n) space
     */
    public static int[] twoSumOptimized(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            if(map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }

            map.put(nums[i], i);
        }

        return new int[]{0,0};
    }

    /*
        O(nlogn) time - nlogn for sort, n for traversal
        O(1) space
     */
    public static int[] twoPointerSoln(int[] nums, int target){
        Arrays.sort(nums);
        int pointerOne = 0;
        int pointerTwo = nums.length - 1;

        for(int i = pointerOne; i < nums.length; i++) {
            IO.println("Comparing " + nums[pointerOne] + " " + nums[pointerTwo] + " to " + target);

            if(nums[pointerOne]+nums[pointerTwo]==target) {
                return new int[]{nums[pointerOne], nums[pointerTwo]};
            }

            if(nums[pointerOne] + nums[pointerTwo] > target) {
                pointerTwo --;
            } else {
                pointerOne ++;
            }
        }
        return new int[]{0,0};
    }

    static void main() {
        IO.println(Arrays.toString(twoSumBrute(new int[]{2, 7, 11, 15}, 9)));
        IO.println(Arrays.toString(twoSumOptimized(new int[]{2, 7, 11, 15}, 9)));
        IO.println(Arrays.toString(twoSumOptimized(new int[]{3,2,4}, 6)));
        IO.println(Arrays.toString(twoSumOptimized(new int[]{3,2,3}, 6)));
        IO.println(Arrays.toString(twoSumOptimized(new int[]{3,3}, 6)));

        IO.println(Arrays.toString(twoPointerSoln(new int[]{2, 7, 11, 15}, 9)));
        IO.println(Arrays.toString(twoPointerSoln(new int[]{3,3}, 6)));
        IO.println(Arrays.toString(twoPointerSoln(new int[]{3,2,3}, 6)));



    }
}
