class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer>map = new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        // minHeap.addAll(map.values());

   for (int count : map.values()) {
    minHeap.offer(count); // offer() adds an element to the heap
 } 
 int count=0;
 while(minHeap.size()>k){
    int val=minHeap.poll();
    count+=val;
 }       
        return   count;
    }
}