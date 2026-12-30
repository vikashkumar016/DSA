class Solution {
    public String kthDistinct(String[] arr, int k) {
    LinkedHashMap<String, Integer> map = new LinkedHashMap<>();
      for(String str:arr){
        map.put(str,map.getOrDefault(str,0)+1);
      }
      ArrayList<String>list= new ArrayList<>();
      for (Map.Entry<String, Integer> entry : map.entrySet()) {
            String key = entry.getKey();
            int value = entry.getValue();
            if(value==1){
                list.add(key);
            }
        }
        System.out.print(list);
        if(list.size()<k){
            return "";
        }
        return list.get(k-1);
    }
}