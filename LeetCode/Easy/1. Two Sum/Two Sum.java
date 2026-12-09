import java.util.*;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        int[] tmp = new int[nums.length];
        for(int i = 0; i < nums.length; i++) {
            tmp[i] = nums[i];
        }
        Arrays.sort(tmp);
        int left = 0;
        int right = nums.length - 1;
        while(true) {
            if(target == tmp[left] + tmp[right]) {
                System.out.println(left + " " + right);
                break;
            }

            int sum = tmp[left] + tmp[right];
            if(sum > target) {
                right--;
            } else if(sum < target){
                left++;
            }
        }

        System.out.println(left + " " + right);
        int firstIdx = -1;
        int secondIdx = nums.length;
        for(int i = 0; i < nums.length; i++) {
            if(tmp[left] == nums[i]) {
                firstIdx = i;
                break;
            }
        }
        for(int i = nums.length-1; i >= 0; i--) {
            if(tmp[right] == nums[i]) {
                secondIdx = i;
                break;
            }
        }
        int[] ans = {firstIdx, secondIdx};
        return ans;
    }
}