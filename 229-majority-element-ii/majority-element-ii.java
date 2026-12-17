class Solution {
    public List<Integer> majorityElement(int[] nums) {
         int n= nums.length;
         List<Integer> ans= new ArrayList<>();
          HashMap<Integer, Integer> map= new HashMap<>();
            for(int i=0; i<n;i++){
                 int ele = nums[i];
                 if(map.containsKey(ele)){
                     int freq=map.get(ele);
                      map.put(ele, freq+1);
                 }
                  else map.put(ele, 1);
            }
             int rem= n/3;
             for(Integer key:map.keySet()){
                 Integer value= map.get(key);
                  if(value >rem){
                     ans.add(key);

                  }
             }
              return ans;

        
    }
}