class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();

        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> (a[1]-b[1]));

        for(int i = 0; i < nums.length; i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0)+1);
        }
        for(int num : map.keySet()){
            pq.add(new int[]{num, map.get(num)});

            if(pq.size() > k){
                pq.poll();
            }
        }
        int[] res = new int[k];
        int i = 0;

        while(!pq.isEmpty()){
            int[]temp = pq.poll();
            res[i] = temp[0];
            i++;
        }
        return res;
    }
}