/**
 * https://leetcode.com/problems/container-with-most-water/description/
 */
class LC11_Container_With_Most_Water {
    //LC: 11. Container With Most Water
    public static int maxArea(int[] height) {

        int left = 0;
        int right = height.length - 1;
        int max_area=0;

        while(left!=right){
            int area = Math.min(height[left], height[right]) * (right - left);
            if(height[left]>height[right]){
                right --;
            }else{
                left++;
            }
            max_area=Math.max(area,max_area);
        }
        return max_area;
    }

    public static void main(String[] args) {
        int[] height = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        int max_water = maxArea(height);
        System.out.println("final_output->" + max_water);

    }
}
