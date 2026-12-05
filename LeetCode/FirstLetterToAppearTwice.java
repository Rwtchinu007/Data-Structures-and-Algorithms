class Solution {
    public char repeatedCharacter(String s) {
        char ans = ' ';
        HashSet<Character> h1 = new HashSet<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(h1.contains(ch)){
               ans = ch;
               break;
            }
            h1.add(ch);
        }

return ans;
    }
}