class Solution {
    public int mostFrequentEven(int[] nums) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int num:nums){
            if(num%2==0){
            map.put(num,map.getOrDefault(num,0)+1);
            }
        }
        int ans = -1;
            int freq=0;
        for(int key:map.keySet()){
        if(freq<map.get(key)){
            freq = map.get(key);
            ans = key;
        }
        else if(freq == map.get(key)){
            ans = Math.min(ans,key);
        }

        
        }
        return ans;

    }
}