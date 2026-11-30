class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int total = nums1.length + nums2.length;
        if (total % 2 == 0) {
            int m1 = getKth(nums1, nums2, total/2);
            int m2 = getKth(nums1, nums2, total/2 + 1);
            return (m1+m2)/2.0;
        } else {
            return getKth(nums1, nums2, (total+1)/2);
        }
    }

    int getKth(int[] nums1, int[] nums2, int k) {
        int[] a = nums1;
        int[] b = nums2;
        if (nums1.length > nums2.length) {
            a = nums2;
            b = nums1;
        }
        if (a.length == 0) {
            return b[k-1];
        }
        if (k == 1) {
            return Math.min(a[0], b[0]);
        }
        int i = Math.min(a.length, k/2);
        int j = Math.min(b.length, k/2);
        if (a[i-1] <= b[j-1]) {
            return getKth(subarray(a, i), b, k-i);
        } else {
            return getKth(a, subarray(b, j), k-j);
        }
    }

    int[] subarray(int a[], int i) {
        int res[] = new int[a.length-i]; 
        for (int j = i; j < a.length; j++) {
            res[j-i] = a[j];
        }
        return res;
    }
}
