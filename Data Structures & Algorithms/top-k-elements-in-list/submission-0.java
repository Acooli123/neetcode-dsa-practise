class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n = nums.length;
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0; i<n; i++){
            map.put(nums[i], map.getOrDefault(nums[i],0)+1);
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>(
            (a,b) -> map.get(b)-map.get(a)
        );

        Object keys[] = map.keySet().toArray();
        for(int i=0; i<keys.length; i++){
            int key = (int)keys[i];
            pq.add(key);
        }

        int ans[] = new int[k];
        for(int i=0; i<k; i++){
            ans[i] = pq.poll();
        }

        return ans;
    }
}
