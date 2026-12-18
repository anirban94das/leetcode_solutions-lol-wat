/**
 * https://leetcode.com/problems/merge-sorted-array/
 */
class LC88_Merge_2_Sorted_Arrays {
    //88. Merge Sorted Array
    public void merge_v1(int[] nums1, int m, int[] nums2, int n) {

        int left = 0;
        int right = 0;
        int arr[] = new int[m + n];
        // System.out.println("lol wat?");
        int c = 0;

        while (left < m && right < n) {
            if (nums1[left] < nums2[right]) {
                arr[c] = nums1[left];
                c++;
                left++;
            } else if (nums1[left] > nums2[right]) {
                arr[c] = nums2[right];
                c++;
                right++;
            } else if (nums1[left] == nums2[right]) {
                arr[c] = nums2[right];
                c++;
                right++;
                arr[c] = nums1[left];
                c++;
                left++;
            }

        }
        while (left < m) {
            arr[c] = nums1[left];
            c++;
            left++;
        }
        while (right < n) {
            arr[c] = nums2[right];
            c++;
            right++;
        }
        for (int i = 0; i < m + n; i++) {
            nums1[i] = arr[i];
        }
    }

    public void merge_v2(int[] nums1, int m, int[] nums2, int n) {

        int left = m-1;
        int right = n-1;
        int arr[] = new int[m + n];
        int c = m + n - 1;

        while (left >= 0 && right >= 0) {
            if (nums1[left] > nums2[right]) {
                nums1[c] = nums1[left];
                c--;
                left--;
            } else if (nums1[left] < nums2[right]) {
                nums1[c] = nums2[right];
                c--;
                right--;
            } else if (nums1[left] == nums2[right]) {
                nums1[c] = nums2[right];
                c--;
                right--;
                nums1[c] = nums1[left];
                c--;
                left--;
            }

        }
        while (left >= 0) {
            nums1[c] = nums1[left];
            c--;
            left--;
        }
        while (right >= 0) {
            nums1[c] = nums2[right];
            c--;
            right--;
        }
    }

}
