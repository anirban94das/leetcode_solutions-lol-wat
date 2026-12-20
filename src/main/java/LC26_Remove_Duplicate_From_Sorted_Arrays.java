import java.util.HashSet;
import java.util.TreeSet;

/**
 * https://leetcode.com/problems/remove-duplicates-from-sorted-array/description/
 */
class LC26_Remove_Duplicate_From_Sorted_Arrays {
    //26. Remove Duplicates from Sorted Array

    /**
     *
     * @param nums
     * @return
     */
    public int removeDuplicates(int[] nums) {
        // System.out.println("lol wat?");
        // TreeSet numberSet=new TreeSet();
        int c = 1;
        int writer_counter = 0;
        int reader_counter = 1;
        while (reader_counter < nums.length) {
            if (nums[reader_counter] != nums[reader_counter - 1]) {
                writer_counter++;
                nums[writer_counter] = nums[reader_counter];
            }
            reader_counter++;
        }
        return writer_counter + 1;
    }
}
