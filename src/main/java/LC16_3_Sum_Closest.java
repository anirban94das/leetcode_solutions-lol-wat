import java.util.*;

/**
 * https://leetcode.com/problems/3sum-closest/
 */
class LC16_3_Sum_Closest {
    //LC: 16. 3Sum Closest

    public int threeSumClosest(int[] nums, int target) {

        List<List<Integer>> answer = new ArrayList<>();
        Arrays.sort(nums);
        // [-2,0,1,1,2]
        int min_Diff[] = {Integer.MAX_VALUE,0,0,0};
        for (int i = 0; i < nums.length; i++) {

            int left = i + 1;
            int right = nums.length - 1;
            while (left < right) {
                int sum = nums[left] + nums[right] + nums[i];
                int diff = Math.abs(target - sum);
                if(diff<min_Diff[0]){
                    min_Diff[0]=diff;
                    min_Diff[1]=i;
                    min_Diff[2]=left;
                    min_Diff[3]=right;
                }
                if (sum > target) {
                    right--;
                } else if (sum < target) {
                    left++;
                } else {
                    left++;
                    right--;
                    while (left < right && nums[left] == nums[left - 1]) left++;
                    while (left < right && nums[right] == nums[right + 1]) right--;
                }
            }
        }
        int sum = nums[min_Diff[1]] + nums[min_Diff[2]] + nums[min_Diff[3]];
        return sum;
    }

    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> hashMap = new HashMap<Integer, Integer>();
        for (int i = 0; i < nums.length; i++) {
            int pair = target - nums[i];
            if (hashMap.containsKey(pair)) {
                Integer integer = hashMap.get(pair);
                return new int[]{integer, i};
            }
            hashMap.put(nums[i], i);
        }
        return new int[]{0, 0};
    }
}
