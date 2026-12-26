class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
       HashMap<Integer, Integer> map = new HashMap<>();
for (int bulb : bulbs) {
    map.put(bulb, map.getOrDefault(bulb, 0) + 1);
}

ArrayList<Integer> list = new ArrayList<>();
for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
    int key = entry.getKey();
    int value = entry.getValue();
    if (value %2!=0) {
        list.add(key);
    }
}
   
       Collections.sort(list); 
  return list;
    }
}