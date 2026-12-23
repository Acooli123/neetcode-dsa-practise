class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int n = piles.length;
        int left = 1;
        int right = 0;

        for(int i=0; i<n; i++){
            right = Math.max(right, piles[i]);
        }

        while(left < right){
            int mid = left + (right - left) / 2;
            
            int totalHour = 0;
            for(int i=0; i<n; i++){
                totalHour += (piles[i] + mid - 1) / mid;
            }

            if(totalHour > h){
                left = mid + 1;
            }else{
                right = mid;
            }
        }

        return left;
    }
}
