class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        // Stack<Integer> st = new Stack<>();
        int ans[] = new int[n];

        for(int i=0; i<n; i++){
            int temp = temperatures[i];

            for(int j=i+1; j<n; j++){

                if(temp < temperatures[j]){
                    ans[i] = j - i;
                    break;
                }

            }
        }

        return ans;
    }
}
