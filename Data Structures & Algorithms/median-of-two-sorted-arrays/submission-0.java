class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int m = nums2.length;
        int k = m+n;

        int ans[] = new int[k];
        for(int i=0; i<n; i++){
            ans[i] = nums1[i];
        }

        for(int i=0; i<m; i++){
            ans[n+i] = nums2[i];
        }

        Arrays.sort(ans);
        double mid;

        if(k % 2 == 0){
            mid = (double)(ans[k/2] + ans[k/2 - 1]) / 2;
        }else{
            mid = (double) ans[k/2];
        }

        return mid;
    }
}
