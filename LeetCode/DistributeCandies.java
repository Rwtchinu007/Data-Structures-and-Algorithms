class Solution {
    public int distributeCandies(int[] candyType) {
        Set<Integer> set = new HashSet<>();
        int allowed = candyType.length/2;
        for(int num:candyType){
            set.add(num);
        }
        if(set.size()>allowed) return Math.min(allowed,set.size());
        if(set.size()<=allowed) return set.size();

     return -1;   
    }
}