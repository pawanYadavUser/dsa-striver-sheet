class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freqMap = new HashMap<>();
        // initialize freq map
        for(int num: nums){
            freqMap.put(num, freqMap.getOrDefault(num,0)+1);
        }

        // create the minHeap
        PriorityQueue <int []> minHeap = new PriorityQueue<>(
            (a,b) -> Integer.compare(a[1],b[1]) 
        );

        //set the minHeap
        for(Map.Entry<Integer, Integer> entry :freqMap.entrySet()){

            int num = entry.getKey();
            int count = entry.getValue();

            minHeap.offer(new int[]{num, count});

            //check for the new element and the root of minHeap
            if(minHeap.size()>k){
                //remove the root node if size exceeds K
                minHeap.poll();
            }

        }

        int[] result = new int[k];

        //fetch all k elements from minheap
        for(int i=0; i<k; i++){
            result[i] = minHeap.poll()[0];
        }

        return result;
        
    }
}
