class Solution {
 public double findMedianSortedArrays(int[] nums1, int[] nums2) {
  if(nums2.length < nums1.length) return findMedianSortedArrays(nums2, nums1);    
      int a = nums1.length, b = nums2.length;
        int median = (a + b + 1) / 2;
        int lo = 0, hi = a;
        while (lo <= hi) {
            int amid = lo + (hi - lo) / 2;
            int bmid = median - amid;

            int aLeft  = amid-1 >=0  ? nums1[amid-1] : Integer.MIN_VALUE;
            int aRight = amid < a    ? nums1[amid]   : Integer.MAX_VALUE;
            int bLeft  = bmid-1 >= 0 ? nums2[bmid-1] : Integer.MIN_VALUE;
            int bRight = bmid < b    ? nums2[bmid]   : Integer.MAX_VALUE;
            
            if (aLeft > bRight) hi = amid - 1;
            else if (bLeft > aRight) lo = amid + 1;
            else {
                if ((a + b) % 2 == 1)
                    return Math.max(aLeft, bLeft);
                return (Math.max(aLeft, bLeft) + Math.min(aRight, bRight)) / 2.0;
            }
        }

        return 0;
    }
}