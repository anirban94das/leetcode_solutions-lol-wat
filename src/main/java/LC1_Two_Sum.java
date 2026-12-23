import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * https://leetcode.com/problems/two-sum/
 */
class LC1_Two_Sum {
    //LC: 1. Two Sum
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> hashMap= new HashMap<Integer,Integer>();
        for(int i=0;i<nums.length;i++) {
            int pair=target-nums[i];
            if(hashMap.containsKey(pair)){
                Integer integer = hashMap.get(pair);
                return new int[]{integer, i};
            }
            hashMap.put(nums[i],i);
        }
        return new int[]{0,0};
    }


    public int[] twoSum_BruteForce(int[] nums, int target) {
        // ---------------------------------------------
        // -===========INITIALIZATION=================--
        // ---====lol this passed the test cases====----
        
        // ---========xxxxxxxxxxxxxxxxx====----
        // ---========xxxxxxxxxxxxxxxxx====----
        // ---========xxxxxxxxxxxxxxxxx====----
        // ---========xxxxxxxxxxxxxxxxx====----
        // ---========xxxxxxxxxxxxxxxxx====----
        int solution[] = new int [2];
        // ---------------------------------------------
        for(int i=0;i<nums.length;i++) {
            for (int j = i + 1; j < nums.length; j++) {
                int firstNum = nums[i];
                int secNum = nums[j];
                // System.out.println("["+firsNum+","+secNum+"]------------lol wat?");
                //lol wat? ............... xD

                if ((firstNum + secNum) == target) {
                    //lol wat? ............... :3
                    solution[0] = i;
                    solution[1] = j;
                }

                if (firstNum == secNum) {
                    //lol wat? ............... ;)
//                    System.out.println("lol wat?");
                    //lol wat? ............... ;(
                }
            }
        }
        return solution;
    }
}
